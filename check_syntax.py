import sys

filepath = r"app\src\main\java\com\example\ruralquest\LessonData.kt"

try:
    with open(filepath, "r", encoding="utf-8") as f:
        lines = f.readlines()
        
    print("Syntax Errors Checking for Uneven Quotes:")
    count = 0
    for i, line in enumerate(lines):
        # We only care about formulas lines for now
        if "formulas =" in line or '"' in line:
            # Simple check for unescaped, odd number of quotes
            # Ignore trailing spaces/newlines
            clean_line = line.strip()
            # If line is part of formulas = listOf( "..." ), each string should be balanced internally,
            # but counting quotes on a single line is a good proxy.
            quote_count = clean_line.count('"') - clean_line.count('\\"')
            
            if quote_count % 2 != 0:
                print(f"Line {i+1}: {clean_line}")
                count += 1
                
    if count == 0:
        print("No uneven quotes found on single lines.")
except Exception as e:
    print(f"Error: {e}")
