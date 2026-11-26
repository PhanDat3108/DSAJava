#!/usr/bin/env python3
"""Biên dịch Java 8 và kiểm thử offline; chạy: python3 verify.py."""
from pathlib import Path
import itertools
import json
import random
import subprocess
import tempfile

ROOT = Path(__file__).resolve().parent
CLASS_NAMES = {e['code']: Path(e['path']).stem for e in json.loads((ROOT / 'catalog.json').read_text())}
CASES = {}

def case(code, data, expected):
    CASES[code] = (data, expected)

case('DSA01001', '3\n011\n111\n0\n', '100 000 1')
case('DSA01002', '3\n5 3\n1 4 5\n3 3\n1 2 3\n5 2\n4 5\n', '2 3 4 1 2 3 1 2')
case('DSA01003', '2\n4\n1 3 4 2\n3\n3 2 1\n', '1 4 2 3 1 2 3')
case('DSA01004', '1\n4 2\n', '12 13 14 23 24 34')
case('DSA01005', '1\n3\n', '123 132 213 231 312 321')
case('DSA01006', '1\n3\n', '321 312 231 213 132 123')
case('DSA01007', '1\n2\n', 'AA AB BA BB')
case('DSA01008', '1\n3 2\n', '011 101 110')
case('DSA01009', '3 2\n', '2 AAB BAA')
case('DSA01010', '2\n5 3\n1 4 5\n3 3\n1 2 3\n', '2 3')
case('DSA01011', '2\n1 123\n2 321\n', '1 132 2 BIGGEST')
case('DSA01012', '1\n2\n', '00 01 11 10')
case('DSA01013', '2\n110\n100\n', '100 111')
case('DSA01014', '5 3 9\n0 0 0\n', '2')
case('DSA01015', '3\n1\n2\n7\n', '9 90 9009')
case('DSA01016', '1\n4\n', '(4) (3 1) (2 2) (2 1 1) (1 1 1 1)')
case('DSA01017', '2\n100\n111\n', '110 100')
case('DSA01018', '2\n5 3\n2 3 4\n5 3\n1 2 3\n', '1 4 5 3 4 5')
case('DSA01019', '1\n4\n', 'HAAA HAHA')
case('DSA01020', '2\n100\n000\n', '011 111')
CASES['DSA01021'] = CASES['DSA01010']
case('DSA01022', '3\n3\n1 2 3\n3\n2 1 3\n3\n3 2 1\n', '1 3 6')
case('DSA01023', '2\n5 3\n1 2 3\n5 3\n3 4 5\n', '1 10')
case('DSA01024', '4 2\nB A C A\n', 'A B A C B C')
case('DSA01025', '1\n3 2\n', 'AB AC BC')
case('DSA01026', '4\n', '8666 8686')
case('DSA01027', '3\n3 1 2\n', '1 2 3 1 3 2 2 1 3 2 3 1 3 1 2 3 2 1')
case('DSA01028', '4 2\n3 1 2 1\n', '1 2 1 3 2 3')
case('CTDL_001', '3\n', '0 0 0 0 1 0 1 0 1 1 1 1')
case('CTDL_002', '3 3\n1 2 3\n', '3 1 2 2')
case('CTDL_004', '4 2\n1 3 2 4\n', '5')
case('DSA02001', '1\n3\n1 2 3\n', '[1 2 3] [3 5] [8]')
case('DSA02002', '1\n3\n1 2 3\n', '[8] [3 5] [1 2 3]')
case('DSA02003', '2\n2\n1 1\n1 1\n2\n0 1\n1 1\n', 'DR RD -1')
CASES['DSA02004'] = CASES['DSA02003']
case('DSA02005', '1\nCAB\n', 'ABC ACB BAC BCA CAB CBA')
case('DSA02006', '1\n4 5\n1 2 3 4\n', '[1 4] [2 3]')
case('DSA02007', '2\n1 1234\n2 1234\n', '4231 4321')
case('DSA02008', '2 5\n1 2\n3 4\n', '2 1 2 2 1')
case('DSA02009', '3\n4 2\n1 2 3 4\n3 2\n2 2 2\n4 2\n0 0 0 0\n', '1 0 1')
case('DSA02010', '1\n3 7\n2 3 5\n', '[2 2 3][2 5]')
case('DSA02011', '2\n4 6\n1 2 3 4\n3 8\n1 2 3\n', '2 -1')
case('DSA02012', '1\n2 3\n1 2 3 4 5 6\n', '3')
case('DSA02013', '1\n2 2 10\n', '1 3 7')
case('DSA02014', '1\n2 2 2\nAB AC\nA B\nC D\n', 'AB AC')
case('DSA02015', '2\n()())()\n(((\n', '(())() ()()() -1')
case('DSA02016', '3\n1\n4\n8\n', '1 2 92')
case('DSA02017', '1\n' + '1 '*64, '8')
case('DSA02018', '2\n1 1 1 1 1\n1 1 1 1 19\n', 'NO YES')
case('DSA02019', '1\n3 3\n0 1\n1 2\n2 0\n', '3')
case('DSA02020', '5\n1\n2\n4\n6\n12\n', '1 2 6 12 60')
case('DSA02021', '4\nABC 1\nABC 4\nABC 7\nABC 12\n', 'A C B A')
dates = [d+'/02/2'+''.join(t) for d in ['02','20','22'] for t in itertools.product('02', repeat=3)]
case('DSA02022', '', '\n'.join(dates))
CASES['DSA02023'] = CASES['DSA01024']
case('DSA02024', '3\n1 3 2\n', '1 2\n1 3')
case('DSA02025', '3\nAB BC CA\n', '2')
case('DSA02026', '3\n1? + 20 = 30\n99 - 10 = ??\n10 * 10 = ??\n', '10 + 20 = 30 99 - 10 = 89 WRONG PROBLEM!')
case('DSA02027', '3\n0 1 5\n1 0 2\n5 2 0\n', '8')
case('DSA02028', '5 3\n0 0 0 0 0\n', '6')
case('DSA02029', '2\n', 'A -> B A -> C B -> C')
case('DSA02030', 'C 2\n', 'AA AB AC BB BC CC')
case('DSA02031', 'C\n', 'ABC ACB BCA CBA')
case('DSA02032', '1\n3 7\n2 3 5\n', '2 {2 2 3} {2 5}')
case('DSA02033', '1\n4\n', '2413 3142')
CASES['DSA02034'] = CASES['DSA02033']
case('DSA02035', '2 2\n12\n21\n', '9')
case('DSA02036', '1\n3\n1 2 3\n', '1 2 1 3 3 2')
case('DSA02037', '1\n3\n1 2 3\n', '2 2 1 3 3 2')
case('DSA02038', '1\n3 2\n3 1 2\n', '1 2 1 3 2 3')
case('DSA02039', '1\n4\n', '5 (4) (3 1) (2 2) (2 1 1) (1 1 1 1)')
case('DSA02041', '3\n1\n10\n6\n', '0 3 2')
case('DSA02045', '1\n3 ABC\n', 'A AB ABC AC B BC C')
case('DSA07001', 'show\npop\npush 3\npush 4\nshow\npop\nshow\n', 'empty 3 4 3')
case('DSA07002', '6\nPRINT\nPOP\nPUSH 3\nPUSH 4\nPOP\nPRINT\n', 'NONE 3')
case('DSA07003', '3\n((a+b))\n(a + (b)/c)\n(a + b*(c-d))\n', 'Yes Yes No')
case('DSA07004', '3\n))(('+'\n()()\n(((\n', '2 0 -1')
case('DSA07005', '2\na-(b-c)\na-(b-(c+d))\n', 'a-b+c a-b+c+d')
case('DSA07006', '(a+(b))\n', '(a+b) a+(b) a+b')
case('DSA07007', '2\na-(b-c) a-b+c\na-(b+c) a-b+c\n', 'YES NO')
case('DSA07008', '3\n(A+B)*C\na^b^c\na-b-c\n', 'AB+C* abc^^ ab-c-')
case('DSA07009', '1\n*+ABC\n', '((A+B)*C)')
case('DSA07010', '1\n*+ABC\n', 'AB+C*')
case('DSA07011', '1\nAB+C*\n', '*+ABC')
case('DSA07012', '1\nAB+C*\n', '((A+B)*C)')
case('DSA07013', '2\n23+4*\n82/\n', '20 4')
case('DSA07014', '2\n*+234\n/82\n', '20 4')
case('DSA07015', '2\n(12+3)*4\n20/3-2\n', '60 4')
case('DSA07016', '2\nIDID\nDDD\n', '13254 4321')
case('DSA07017', '1\n5\n1 3 2 4 1\n', '2 1 1 -1 -1')
case('DSA07018', '1\n3*x^8 + 7*x^2 + 4*x^0\n11*x^6 + 9*x^2 + 2*x^1 + 3*x^0\n', '3*x^8 + 11*x^6 + 16*x^2 + 2*x^1 + 7*x^0')
case('DSA07019', '2\n7\n6 2 5 4 5 1 6\n2\n2000000000 2000000000\n', '12 4000000000')
case('DSA07021', '3\n)()())\n(((\n()(())\n', '4 0 6')
case('DSA07022', '1\n7\n1 1 2 3 4 2 1\n', '-1 -1 1 2 2 1 -1')
case('DSA07023', '2\nhello world\na b c\n', 'world hello c b a')
case('DSA07024', '2\n3\n4 4 4\n5\n1 2 3 4 5\n', '0 3')
case('DSA07027', '1\n4\n4 5 2 25\n', '5 25 25 -1')
case('DSA07028', '1\n7\n100 80 60 70 60 75 85\n', '1 1 1 2 1 4 6')
case('DSA07029', '3\n2[a3[b]]\n[x]y\n10[z]\n', 'abbbabbb xy zzzzzzzzzz')
case('DSA07030', '1\n3 4\n0 1 1 0\n1 1 1 1\n1 1 1 1\n', '8')
case('DSA07041', '2\n())(()\n(((\n', '4 0')
case('DSA07045', 'abc<<-d>e\n', 'dbec')
case('DSA07110', '3\n{[()]}\n([)]\n)(\n', 'YES NO NO')
for target, original in {
    'TH_ChenhLechNhoNhat':'DSA02035','TH_DayConTangDan':'DSA02024',
    'TH_TongCacSoTuNhien':'DSA02039','TH_DoanLienTiep':'DSA07028',
}.items(): CASES[target] = CASES[original]
case('TH_DayConTongBangS', '4 6\n1 2 3 4\n', '2')
case('TH_MinVaMax', '7\n6 2 5 4 5 1 6\n', '12')
case('TH_MeCung', '1\n2\n1 1\n1 1\n', '2 DR RD')
case('TH_QuanHau', '2\n'+'1 '*64+'\n'+'2 '*64, 'Test 1: 8 Test 2: 16')
case('TH_NguoiDuLich', '3\n0 1 5\n1 0 2\n5 2 0\n', '(1,2,3,1) 8')
case('TH_HoanViNguoc', '1\n3\n', '321,312,231,213,132,123')
case('TH_XauAB', '1\n2\n', 'AA,AB,BA,BB')
case('TH_ToHopNguoc', '1\n4 2\n', '3 4 2 4 2 3 1 4 1 3 1 2')
case('TH_MaSo', '1\n', 'A1')
prime_digits = [''.join(p) for p in itertools.permutations('2357') if p[-1] != '2']
case('TH_ChuSoNguyenTo', '4\n', '\n'.join(prime_digits))
case('TH_CaroNgang', '1\n5 X\n', 'XXXXX')
case('TH_So2UuThe', '1\n5\n', '2 22 122 202 212')
case('TH_LocPhatDoiXung', '1\n4\n', '66 88 6666 6886')
case('TH_SoNguyenThuy', '1\n4\n', '44 55 4444 4554')
case('TH_SoLocPhat', '1\n2\n', '4 66 68 86 88')
case('TH_NhiPhanDoiXungChan', '1\n4\n', '00 11 0000 0110 1001 1111')
case('TH_SoMayManTiepTheo', '1 10\n', '169')
case('TH_BieuThucDung', '3\n(a+(b))\n)(\nabc\n', '2 -1 0')
case('TH_CauDungQuyTac', '2\n[ graph ] ( binary tree ).\n([)]\n', 'YES NO')
case('TH_DanhSoCapNgoac', '1\n(a+(b))()\n', '1 2 2 1 3 3')
case('TH_NgoacVuongLonNhat', '([])()[[]]\n', '3')
case('TH_HinhChuNhatDonSac', '5 3\n2 2 2\n', '9')
case('TH_DaoTu', '1\nABC DEF\n', 'CBA FED')


def verify(build, code, data, expected):
    result = subprocess.run(['java', '-cp', str(build), CLASS_NAMES[code]], input=data, text=True,
                            capture_output=True, timeout=15)
    if result.returncode or result.stdout.split() != str(expected).split():
        raise AssertionError(f'{code}\nINPUT: {data!r}\nEXPECTED: {expected!r}\nACTUAL: {result.stdout!r}\n{result.stderr}')


def randomized(build):
    rng = random.Random(3108)
    checks = 0
    # Vét cạn hoán vị/tổ hợp để kiểm tra thứ tự và cấu hình đầu/cuối.
    for code in ['DSA01003', 'DSA01022']:
        data, expected = [], []
        for n in range(1, 7):
            permutations = list(itertools.permutations(range(1, n + 1)))
            for i, p in enumerate(permutations):
                data.append(str(n)+'\n'+' '.join(map(str, p)))
                expected.append(' '.join(map(str, permutations[(i+1) % len(permutations)])) if code.endswith('003') else str(i+1))
        verify(build, code, str(len(data))+'\n'+'\n'.join(data), '\n'.join(expected)); checks += len(data)
    for code in ['DSA01002', 'DSA01018', 'DSA01023']:
        data, expected = [], []
        for n in range(1, 8):
            for k in range(1, n + 1):
                combinations = list(itertools.combinations(range(1, n + 1), k))
                for i, p in enumerate(combinations):
                    data.append(f'{n} {k}\n'+' '.join(map(str, p)))
                    answer = str(i+1) if code.endswith('023') else ' '.join(map(str, combinations[(i+(1 if code.endswith('002') else -1)) % len(combinations)]))
                    expected.append(answer)
        verify(build, code, str(len(data))+'\n'+'\n'.join(data), '\n'.join(expected)); checks += len(data)
    # Oracle O(n^2) độc lập cho các bài stack đơn điệu.
    for code in ['DSA07019','DSA07024','DSA07027','DSA07028','DSA07022','DSA07017']:
        data, expected = [], []
        for _ in range(100):
            a = [rng.randint(1, 12) for _ in range(rng.randint(1, 12))]; n = len(a)
            data.append(str(n)+'\n'+' '.join(map(str, a)))
            if code in ['DSA07019','DSA07024']:
                values = [min(a[l:r+1])*(r-l+1) if code.endswith('019') else (min(a[l:r+1]) if min(a[l:r+1]) <= r-l+1 else 0) for l in range(n) for r in range(l,n)]
                answer = [max(values)]
            elif code.endswith('027'):
                answer = [next((v for v in a[i+1:] if v>a[i]),-1) for i in range(n)]
            elif code.endswith('022'):
                answer = [next((v for v in a[i+1:] if a.count(v)>a.count(a[i])),-1) for i in range(n)]
            elif code.endswith('028'):
                answer = [i-next((j for j in range(i-1,-1,-1) if a[j]>a[i]),-1) for i in range(n)]
            else:
                answer = []
                for i in range(n):
                    j = next((j for j in range(i+1,n) if a[j]>a[i]),None)
                    answer.append(-1 if j is None else next((v for v in a[j+1:] if v<a[j]),-1))
            expected.append(' '.join(map(str, answer)))
        verify(build, code, '100\n'+'\n'.join(data), '\n'.join(expected)); checks += 100
    # Mọi cặp đổi vị trí (k <= 2) làm oracle cho bài đổi chữ số.
    data, expected = [], []
    for _ in range(80):
        s = ''.join(str(rng.randint(1,9)) for _ in range(rng.randint(2,6))); k = rng.randint(0,2)
        reachable = {s}
        for step in range(k):
            following = set(reachable)
            for value in reachable:
                for i in range(len(value)):
                    for j in range(i+1,len(value)):
                        a = list(value); a[i],a[j] = a[j],a[i]; following.add(''.join(a))
            reachable = following
        data.append(f'{k} {s}'); expected.append(max(reachable))
    verify(build, 'DSA02007', '80\n'+'\n'.join(data), '\n'.join(expected)); checks += 80
    # Chia nhóm: duyệt mọi phép gán các phần tử nhỏ vào k nhóm.
    data, expected = [], []
    for _ in range(70):
        a = [rng.randint(1,6) for _ in range(rng.randint(2,7))]; k = rng.randint(1,min(3,len(a)))
        possible = False
        if sum(a) % k == 0:
            target = sum(a)//k
            for assignment in itertools.product(range(k), repeat=len(a)):
                sums = [0]*k
                for value, group in zip(a, assignment): sums[group] += value
                if sums == [target]*k: possible = True; break
        data.append(f'{len(a)} {k}\n'+' '.join(map(str,a))); expected.append(str(int(possible)))
    verify(build, 'DSA02009', '70\n'+'\n'.join(data), '\n'.join(expected)); checks += 70
    # Vị trí ký tự: tạo chuỗi thật để đối chiếu truy ngược đệ quy.
    s = 'ABCD'; expanded = s
    while len(expanded) < 256: expanded += expanded[-1]+expanded[:-1]
    verify(build, 'DSA02021', '256\n'+'\n'.join(f'{s} {i+1}' for i in range(256)), ' '.join(expanded[:256])); checks += 256
    # Máy ATM: vét cạn tập con, mỗi tờ tiền được dùng một lần.
    data, expected = [], []
    for _ in range(80):
        a = [rng.randint(1,20) for _ in range(rng.randint(1,10))]; target = rng.randint(1,60)
        answer = min((len(sub) for k in range(len(a)+1) for sub in itertools.combinations(a,k) if sum(sub)==target),default=-1)
        data.append(f'{len(a)} {target}\n'+' '.join(map(str,a))); expected.append(str(answer))
    verify(build, 'DSA02011', '80\n'+'\n'.join(data), '\n'.join(expected)); checks += 80
    return checks


def main():
    catalog = json.loads((ROOT/'catalog.json').read_text())
    assert {e['code'] for e in catalog} == set(CASES), 'Danh mục và bộ test không khớp'
    with tempfile.TemporaryDirectory(prefix='dsajava-test-') as folder:
        build = Path(folder)
        subprocess.run(['javac','--release','8','-encoding','UTF-8','-d',str(build)] +
                       [str(ROOT/e['path']) for e in catalog],check=True)
        for code,(data,expected) in CASES.items(): verify(build,code,data,expected)
        print(f'PASS: biên dịch Java 8 và {len(CASES)} bộ kiểm thử theo bài.')
        count = randomized(build)
        print(f'PASS: {count} trường hợp đối chiếu vét cạn/ngẫu nhiên.')

if __name__ == '__main__':
    main()
