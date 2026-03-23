import sys
import os

# Add the backend directory to sys.path
backend_path = r'c:\Users\sande\Downloads\vidyaquest_backend'
sys.path.insert(0, backend_path)

try:
    from app import app
    print("Backend loaded successfully.")
    
    routes = [str(rule) for rule in app.url_map.iter_rules()]
    print("\nRegistered Routes:")
    for r in sorted(routes):
        print(f" - {r}")
        
    expected = ['/api/attendance', '/api/assignments', '/api/announcements']
    missing = [e for e in expected if not any(e in r for r in routes)]
    
    if not missing:
        print("\nSUCCESS: All expected routes found.")
    else:
        print(f"\nFAILURE: Missing routes: {missing}")

except Exception as e:
    print(f"Error: {e}")
    import traceback
    traceback.print_exc()
