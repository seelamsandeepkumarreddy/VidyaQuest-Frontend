package com.example.ruralquest

import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.activity.compose.BackHandler
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ruralquest.api.*
import com.example.ruralquest.ui.theme.RuralQuestTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.ui.graphics.SolidColor

enum class ForgotPasswordState {
    REQUEST, VERIFY, RESET, SUCCESS
}

@Composable
fun ForgotPasswordScreen(
    onBackToLogin: () -> Unit = {},
    onBackClick: () -> Unit = {}
) {
    BackHandler(onBack = {
        if (onBackClick != {}) onBackClick()
        else {
             // Fallback local logic if no global handler is provided
             onBackToLogin()
        }
    })
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    
    var currentState by remember { mutableStateOf(ForgotPasswordState.REQUEST) }
    var contact by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    
    // OTP States
    val otpValues = remember { mutableStateListOf("", "", "", "", "", "") }
    val focusRequesters = remember { List(6) { FocusRequester() } }
    
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    
    var timerSeconds by remember { mutableStateOf(19) }

    fun handleSendOtp() {
        if (contact.isBlank()) {
            Toast.makeText(context, "Please enter email", Toast.LENGTH_SHORT).show()
            return
        }
        
        isLoading = true
        scope.launch {
            try {
                val response = RetrofitClient.instance.forgotPassword(ForgotPasswordRequest(email = contact))
                if (response.isSuccessful) {
                    currentState = ForgotPasswordState.VERIFY
                    Toast.makeText(context, "OTP sent to $contact", Toast.LENGTH_SHORT).show()
                } else {
                    val errorMsg = response.errorBody()?.string() ?: "Failed to send OTP"
                    Toast.makeText(context, errorMsg, Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(context, "Network error: ${e.message}", Toast.LENGTH_SHORT).show()
            } finally {
                isLoading = false
            }
        }
    }

    fun handleVerifyOtp() {
        val otp = otpValues.joinToString("")
        if (otp.length != 6) {
            Toast.makeText(context, "Please enter 6-digit OTP", Toast.LENGTH_SHORT).show()
            return
        }
        
        isLoading = true
        scope.launch {
            try {
                val response = RetrofitClient.instance.verifyOtp(VerifyOtpRequest(email = contact, otp = otp))
                if (response.isSuccessful) {
                    currentState = ForgotPasswordState.RESET
                } else {
                    Toast.makeText(context, "Invalid OTP", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(context, "Network error", Toast.LENGTH_SHORT).show()
            } finally {
                isLoading = false
            }
        }
    }

    fun handleResetPassword() {
        if (newPassword.isBlank() || confirmPassword.isBlank()) {
            Toast.makeText(context, "Please enter passwords", Toast.LENGTH_SHORT).show()
            return
        }
        if (newPassword != confirmPassword) {
            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_SHORT).show()
            return
        }
        
        isLoading = true
        scope.launch {
            try {
                val response = RetrofitClient.instance.resetPassword(ResetPasswordRequest(email = contact, password = newPassword))
                if (response.isSuccessful) {
                    currentState = ForgotPasswordState.SUCCESS
                } else {
                    Toast.makeText(context, "Failed to reset password", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(context, "Network error", Toast.LENGTH_SHORT).show()
            } finally {
                isLoading = false
            }
        }
    }
    
    LaunchedEffect(currentState) {
        if (currentState == ForgotPasswordState.VERIFY) {
            timerSeconds = 19
        }
    }
    
    LaunchedEffect(currentState, timerSeconds) {
        if (currentState == ForgotPasswordState.VERIFY && timerSeconds > 0) {
            delay(1000)
            timerSeconds -= 1
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        colorResource(id = R.color.blue_light_bg).copy(alpha = 0.3f)
                    )
                )
            )
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            // Header Row with Back Button
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.CenterStart
            ) {
                IconButton(onClick = {
                    if (currentState == ForgotPasswordState.REQUEST) onBackToLogin()
                    else currentState = ForgotPasswordState.values()[currentState.ordinal - 1]
                }) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_arrow_back),
                        contentDescription = "Back",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
                
                Text(
                    text = when(currentState) {
                        ForgotPasswordState.VERIFY -> stringResource(id = R.string.otp_title)
                        ForgotPasswordState.RESET -> stringResource(id = R.string.new_password_title)
                        ForgotPasswordState.SUCCESS -> ""
                        else -> stringResource(id = R.string.forgot_password_title)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Illustrative Icon
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .background(colorResource(id = R.color.green_primary).copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                val (iconRes, iconColor) = when (currentState) {
                    ForgotPasswordState.REQUEST -> R.drawable.ic_profile to colorResource(id = R.color.green_primary)
                    ForgotPasswordState.VERIFY -> R.drawable.ic_shield to colorResource(id = R.color.green_primary)
                    ForgotPasswordState.RESET -> R.drawable.ic_lock to colorResource(id = R.color.green_primary)
                    ForgotPasswordState.SUCCESS -> R.drawable.ic_check_circle to colorResource(id = R.color.green_primary)
                }
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    modifier = Modifier.size(56.dp),
                    tint = iconColor
                )
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Dynamic Content based on State
            AnimatedContent(
                targetState = currentState,
                transitionSpec = {
                    fadeIn() + slideInHorizontally() togetherWith fadeOut() + slideOutHorizontally()
                },
                label = "ForgotPassState"
            ) { state ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.padding(32.dp),
                            color = colorResource(id = R.color.green_primary)
                        )
                    } else {
                        when (state) {
                            ForgotPasswordState.REQUEST -> RequestLayout(
                                contact = contact,
                                onContactChange = { contact = it },
                                onContinue = ::handleSendOtp
                            )
                            ForgotPasswordState.VERIFY -> VerifyLayout(
                                otpValues = otpValues,
                                focusRequesters = focusRequesters,
                                timerSeconds = timerSeconds,
                                onContinue = ::handleVerifyOtp,
                                onResendCode = ::handleSendOtp
                            )
                            ForgotPasswordState.RESET -> ResetLayout(
                                password = newPassword,
                                confirmPassword = confirmPassword,
                                onPasswordChange = { newPassword = it },
                                onConfirmPasswordChange = { confirmPassword = it },
                                passwordVisible = passwordVisible,
                                onPasswordVisibleToggle = { passwordVisible = !passwordVisible },
                                onContinue = ::handleResetPassword
                            )
                            ForgotPasswordState.SUCCESS -> SuccessLayout(
                                onLoginClick = onBackToLogin
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RequestLayout(contact: String, onContactChange: (String) -> Unit, onContinue: () -> Unit) {
    Text(
        text = stringResource(id = R.string.forgot_password_title),
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(12.dp))
    Text(
        text = stringResource(id = R.string.forgot_password_desc),
        fontSize = 14.sp,
        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
        textAlign = TextAlign.Center,
        modifier = Modifier.padding(horizontal = 16.dp)
    )
    Spacer(modifier = Modifier.height(40.dp))
    OutlinedTextField(
        value = contact,
        onValueChange = onContactChange,
        placeholder = { Text(text = stringResource(id = R.string.enter_contact)) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = colorResource(id = R.color.green_primary)
        )
    )
    Spacer(modifier = Modifier.height(32.dp))
    Button(
        onClick = onContinue,
        modifier = Modifier.fillMaxWidth().height(56.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.green_primary))
    ) {
        Text(text = stringResource(id = R.string.btn_reset_password), fontWeight = FontWeight.Bold, fontSize = 16.sp)
    }
}

@Composable
fun VerifyLayout(
    otpValues: List<String>,
    focusRequesters: List<FocusRequester>,
    timerSeconds: Int,
    onContinue: () -> Unit,
    onResendCode: () -> Unit
) {
    val focusManager = LocalFocusManager.current

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(id = R.string.otp_desc),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(id = R.string.otp_sub_desc),
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                otpValues.forEachIndexed { index, value ->
                    OtpBox(
                        value = value,
                        onValueChange = { newValue ->
                            if (newValue.length <= 1) {
                                (otpValues as MutableList<String>)[index] = newValue
                                if (newValue.isNotEmpty()) {
                                    if (index < 5) {
                                        focusRequesters[index + 1].requestFocus()
                                    } else {
                                        focusManager.clearFocus()
                                    }
                                }
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 4.dp)
                            .focusRequester(focusRequesters[index]),
                        isFocused = false // handled by focus system
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = onContinue,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(id = R.color.green_primary).copy(alpha = 0.4f),
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = stringResource(id = R.string.btn_verify_code),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.White
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            val timerText = buildAnnotatedString {
                append("Resend code in ")
                withStyle(SpanStyle(
                    color = colorResource(id = R.color.green_primary),
                    fontWeight = FontWeight.Bold
                )) {
                    append("${timerSeconds}s")
                }
            }
            
            Text(
                text = timerText,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                modifier = Modifier.clickable(enabled = timerSeconds == 0) {
                    onResendCode()
                }
            )
            if (timerSeconds == 0) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Resend Code",
                    color = colorResource(id = R.color.green_primary),
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onResendCode() }
                )
            }
        }
    }
}

@Composable
fun OtpBox(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    isFocused: Boolean
) {
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .aspectRatio(1f)
            .border(
                width = 2.dp,
                color = if (value.isNotEmpty()) colorResource(id = R.color.green_primary) else Color.Gray.copy(alpha = 0.3f),
                shape = RoundedCornerShape(12.dp)
            ),
        textStyle = MaterialTheme.typography.headlineSmall.copy(
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface 
        ),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        cursorBrush = SolidColor(colorResource(id = R.color.green_primary)),
        decorationBox = { innerTextField ->
            Box(
                contentAlignment = Alignment.Center
            ) {
                innerTextField()
            }
        }
    )
}

@Composable
fun ResetLayout(
    password: String, confirmPassword: String,
    onPasswordChange: (String) -> Unit, onConfirmPasswordChange: (String) -> Unit,
    passwordVisible: Boolean, onPasswordVisibleToggle: () -> Unit,
    onContinue: () -> Unit
) {
    Text(
        text = stringResource(id = R.string.new_password_title),
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold
    )
    Spacer(modifier = Modifier.height(12.dp))
    Text(
        text = stringResource(id = R.string.new_password_desc),
        fontSize = 14.sp,
        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(40.dp))
    
    OutlinedTextField(
        value = password,
        onValueChange = onPasswordChange,
        placeholder = { Text(text = stringResource(id = R.string.password)) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        trailingIcon = {
            IconButton(onClick = onPasswordVisibleToggle) {
                Icon(painter = painterResource(id = if(passwordVisible) R.drawable.ic_visibility else R.drawable.ic_visibility_off), contentDescription = null)
            }
        },
        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = colorResource(id = R.color.green_primary))
    )
    Spacer(modifier = Modifier.height(16.dp))
    OutlinedTextField(
        value = confirmPassword,
        onValueChange = onConfirmPasswordChange,
        placeholder = { Text(text = stringResource(id = R.string.confirm_password)) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        visualTransformation = PasswordVisualTransformation(),
        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = colorResource(id = R.color.green_primary))
    )
    
    Spacer(modifier = Modifier.height(32.dp))
    Button(
        onClick = onContinue,
        modifier = Modifier.fillMaxWidth().height(56.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.green_primary))
    ) {
        Text(text = stringResource(id = R.string.btn_update_password), fontWeight = FontWeight.Bold, fontSize = 16.sp)
    }
}

@Composable
fun SuccessLayout(onLoginClick: () -> Unit) {
    Text(
        text = stringResource(id = R.string.password_reset_success),
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center
    )
    Spacer(modifier = Modifier.height(12.dp))
    Text(
        text = "Your password has been changed successfully. You can now login with your new password.",
        fontSize = 14.sp,
        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
        textAlign = TextAlign.Center,
        modifier = Modifier.padding(horizontal = 16.dp)
    )
    Spacer(modifier = Modifier.height(40.dp))
    Button(
        onClick = onLoginClick,
        modifier = Modifier.fillMaxWidth().height(56.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.green_primary))
    ) {
        Text(text = stringResource(id = R.string.login_now), fontWeight = FontWeight.Bold, fontSize = 16.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun ForgotPasswordPreview() {
    RuralQuestTheme {
        ForgotPasswordScreen()
    }
}
