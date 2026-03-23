import re

filepath = r"app\src\main\java\com\example\ruralquest\LessonData.kt"

with open(filepath, "r", encoding="utf-8") as f:
    content = f.read()

# Pattern to find 'createFourPages("GRADE", "SUBJECT",'
pattern = re.compile(r'createFourPages\(\s*"(\d+)"\s*,\s*"([^"]+)"\s*,')

matches = pattern.findall(content)

counts = {}
for grade, subject in matches:
    key = f"Grade {grade} - {subject}"
    counts[key] = counts.get(key, 0) + 1

print("Implemented Chapters Count:")
for key in sorted(counts.keys()):
    print(f"{key}: {counts[key]} chapters")

# Check all combinations
grades = ["8", "9", "10"]
subjects = ["Math", "Science", "English", "Social Studies", "Hindi", "Telugu"] # "Mathematics" is sometimes used instead of "Math", we'll check output

for g in grades:
    for s in subjects:
        # Check if they exist (allowing for Math/Mathematics variation)
        count = counts.get(f"Grade {g} - {s}", 0)
        if s == "Math" and count == 0:
             count = counts.get(f"Grade {g} - Mathematics", 0)
        
        if count < 5:
            print(f"WARNING: Grade {g} - {s} only has {count} implemented chapters!")
