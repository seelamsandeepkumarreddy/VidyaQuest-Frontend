import re

main_path = r"app\src\main\java\com\example\ruralquest\MainActivity.kt"
lesson_path = r"app\src\main\java\com\example\ruralquest\LessonData.kt"

with open(main_path, "r", encoding="utf-8") as f:
    main_content = f.read()

with open(lesson_path, "r", encoding="utf-8") as f:
    lesson_content = f.read()

# Extract offline chapters from MainActivity.kt
pattern = re.compile(r'"(\d+)"\s*->\s*listOf\((.*?)\)')
offline_chapters = set()
for match in pattern.finditer(main_content):
    grade = match.group(1)
    chapters_str = match.group(2)
    chapters = [c.strip().strip('"') for c in chapters_str.split('", "') if c.strip()]
    chapters = [c.replace('"', '') for c in chapters]
    for c in chapters:
        offline_chapters.add(c)

# Now check formulas in LessonData.kt for these chapters
missing_formulas = []
lesson_pattern = re.compile(r'"([^"]+)"\s*->\s*createFourPages\([^)]*formulas\s*=\s*listOf\((.*?)\)(?=\s*\))', re.DOTALL)
implemented = lesson_pattern.finditer(lesson_content)

formula_counts = {}
for match in implemented:
    chapter = match.group(1)
    formulas_str = match.group(2)
    quote_count = formulas_str.count('"') - formulas_str.count('\\"')
    actual_count = quote_count // 2
    formula_counts[chapter] = actual_count

with open("verify_out_utf8.txt", "w", encoding="utf-8") as out:
    for chapter in offline_chapters:
        count = formula_counts.get(chapter, 0)
        if count < 10:
            missing_formulas.append((chapter, count))

    out.write(f"Total Offline Chapters defined in MainActivity: {len(offline_chapters)}\n")
    out.write(f"Chapters with less than 10 formulas:\n")
    for chapter, count in missing_formulas:
        out.write(f" - {chapter}: {count} formulas\n")
    if not missing_formulas:
        out.write("All offline chapters have at least 10 formulas!\n")
