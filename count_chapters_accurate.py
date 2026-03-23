import re

filepath = r"app\src\main\java\com\example\ruralquest\LessonData.kt"

with open(filepath, "r", encoding="utf-8") as f:
    content = f.read()

functions = [
    ("Math", "getMathPages"),
    ("Science", "getSciencePages"),
    ("English", "getEnglishPages"),
    ("Social Studies", "getSSPages"),
    ("Hindi", "getHindiPages"),
    ("Telugu", "getTeluguPages")
]

grades = ["8", "9", "10"]

print("--- Implemented Chapter Counts ---")
missing_combinations = []

for subject_name, func_name in functions:
    # Find the function body
    func_pattern = re.compile(rf'fun {func_name}\(.*?\)\s*:\s*List<LessonContent>\s*{{(.*?)^\s*private fun', re.MULTILINE | re.DOTALL)
    match = func_pattern.search(content)
    
    if match:
        func_body = match.group(1)
    else:
        # If it's the last function, match till end of file
        func_pattern_end = re.compile(rf'fun {func_name}\(.*?\)\s*:\s*List<LessonContent>\s*{{(.*)', re.MULTILINE | re.DOTALL)
        match_end = func_pattern_end.search(content)
        if match_end:
            func_body = match_end.group(1)
        else:
            func_body = ""

    for grade in grades:
        # Find the when block for this grade
        grade_pattern = re.compile(rf'"{grade}"\s*->\s*when\s*\([^)]*\)\s*{{(.*?)(?="\d+"\s*->|else\s*->\s*emptyList|else\s*->\s*emptySet|else\s*->\s*getFallbackPages|\Z)', re.MULTILINE | re.DOTALL)
        grade_match = grade_pattern.search(func_body)
        
        count = 0
        if grade_match:
            grade_body = grade_match.group(1)
            # Count the occurrences of "chapter_name" -> createFourPages
            count = len(re.findall(r'"[^"]+"\s*->\s*createFourPages', grade_body))
            
        print(f"Grade {grade} - {subject_name}: {count} chapters")
        if count < 5:
            missing_combinations.append((grade, subject_name, count))

print("\n--- Summary of Deficiencies ---")
for grade, subj, count in missing_combinations:
    print(f"Grade {grade} {subj} needs {5 - count} more chapters (currently {count}).")
