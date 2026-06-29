from pathlib import Path
root = Path(r'C:\Users\Pablo Felipe\OneDrive\Desktop\Projeto Java')
pairs = [('Sistema_Bancario', 'sistema_bancario'), ('Sistema_BancarioPablo', 'sistema_bancario_pablo')]
for folder, pkg in pairs:
    project = root / folder
    for path in project.glob('*.java'):
        text = path.read_text(encoding='utf-8')
        if text.startswith('package '):
            continue
        path.write_text(f'package {pkg};\n\n' + text, encoding='utf-8')
