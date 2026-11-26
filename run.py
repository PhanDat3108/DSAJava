#!/usr/bin/env python3
"""Chạy một bài: python3 run.py DSA01001 < input.txt."""
import argparse
import json
from pathlib import Path
import subprocess
import tempfile

root = Path(__file__).resolve().parent
catalog = {entry['code']: entry for entry in json.loads((root / 'catalog.json').read_text())}
parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument('code', choices=sorted(catalog))
parser.add_argument('--export-main', metavar='FILE', help='Xuất lời giải với class Main để nộp bài, không chạy')
args = parser.parse_args()
source = root / catalog[args.code]['path']
class_name = source.stem
if args.export_main:
    destination = Path(args.export_main)
    if destination.exists():
        parser.error(f'Tệp đã tồn tại: {destination}; hãy chọn đường dẫn khác.')
    destination.write_text(source.read_text().replace('public class ' + class_name, 'public class Main'), encoding='utf-8')
    print(f'Đã xuất {destination}')
else:
    with tempfile.TemporaryDirectory(prefix='dsajava-run-') as build:
        subprocess.run(['javac', '-encoding', 'UTF-8', '-d', build, str(source)], check=True)
        raise SystemExit(subprocess.run(['java', '-cp', build, class_name]).returncode)
