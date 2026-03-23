import re
import os

# Read MainActivity.kt to extract all chapters
main_activity_path = r"app\src\main\java\com\example\ruralquest\MainActivity.kt"
with open(main_activity_path, "r", encoding="utf-8") as f:
    main_content = f.read()

# Extract list of chapters from MainActivity.kt
# Looking for lines like ` "8" -> listOf("...", "...") ` or ` "9" -> listOf(...) `
pattern = re.compile(r'"(\d+)"\s*->\s*listOf\((.*?)\)')
main_chapters = {}
current_subject = None

for line in main_content.split('\n'):
    if "// Math" in line: current_subject = "Math"
    elif "// Science" in line: current_subject = "Science"
    elif "// English" in line: current_subject = "English"
    elif "// Social Studies" in line: current_subject = "Social Studies"
    elif "// Hindi - All chapters" in line: current_subject = "Hindi"
    elif "// Telugu" in line: current_subject = "Telugu"

    match = pattern.search(line)
    if match and current_subject:
        grade = match.group(1)
        chapters_str = match.group(2)
        # Handle set elements and quotes correctly
        chapters = [c.strip().strip('"') for c in chapters_str.split('", "') if c.strip()]
        # Clean up first and last quotes if needed
        chapters = [c.replace('"', '') for c in chapters]
        
        main_chapters[f"{grade}-{current_subject}"] = chapters

# Read LessonData.kt to extract implemented chapters
lesson_data_path = r"app\src\main\java\com\example\ruralquest\LessonData.kt"
with open(lesson_data_path, "r", encoding="utf-8") as f:
    lesson_content = f.read()

# Extract implemented chapters
# Looking for lines like ` "Chapter Name" -> createFourPages(`
lesson_pattern = re.compile(r'"([^"]+)"\s*->\s*createFourPages\(')
implemented_chapters = lesson_pattern.findall(lesson_content)

print("--- Missing Chapters Check ---")
for key, chapters in main_chapters.items():
    missing = [c for c in chapters if c not in implemented_chapters]
    if missing:
        print(f"{key}: Missing {len(missing)} chapters:")
        for m in missing:
            print(f"  - {m}")
print("--- Check Complete ---")
