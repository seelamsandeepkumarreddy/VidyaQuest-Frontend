import re

main_path = r"app\src\main\java\com\example\ruralquest\MainActivity.kt"

with open(main_path, "r", encoding="utf-8") as f:
    main_content = f.read()

# Extract offline chapters from MainActivity.kt
pattern = re.compile(r'"(\d+)"\s*->\s*listOf\((.*?)\)')
offline_chapters_per_grade = {}

for match in pattern.finditer(main_content):
    grade = match.group(1)
    chapters_str = match.group(2)
    chapters = [c.strip().strip('"') for c in chapters_str.split('", "') if c.strip()]
    chapters = [c.replace('"', '') for c in chapters]
    print(f"Grade {grade} -> Found {len(chapters)} offline chapters in one of the lists")
