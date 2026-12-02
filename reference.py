import math as m, csv
from pathlib import Path
from scipy.optimize import brentq
import numpy as np
p=Path(__file__).parent; out=p/'src/test/resources/tables'; out.mkdir(exist_ok=True,parents=True)
pi=m.pi
names=['Sin','Cos','Tan','Cot','Sec','Csc','Ln','Log2','Log3','Log5']
def val(n,x):
 s=m.sin(x); c=m.cos(x)
 if n=='Sin': return s
 if n=='Cos': return c
 if n in ['Tan','Sec']: return m.nan if abs(c)<1e-14 else (s if n=='Tan' else 1)/c
 if n in ['Cot','Csc']: return m.nan if abs(s)<1e-14 else (c if n=='Cot' else 1)/s
 if n in ['Ln','Log2','Log3','Log5']: return m.nan if x<=0 else m.log(x)/(1 if n=='Ln' else m.log(int(n[3:])))
 if x<=0:
  if abs(s)<1e-14 or abs(c)<1e-14:return m.nan
  t=s/c;q=c/s;e=1/c;z=1/s;a=((((t+s)-z)*(e*s)-(s/s))*q*c)/z
  return (a**3+s-(z-(e+q+c))**2)/z-(s/(q/z-q)*t)**3
 if x==1:return m.nan
 l=m.log(x);b=l/m.log(2);d=l/m.log(3);f=l/m.log(5)
 return l*d/b-b+d-f**6
# log branch polynomial in u=ln(x), used only for independent analysis
A=m.log(2)/m.log(3)-1/m.log(2)+1/m.log(3); B=m.log(5)**6
u=m.copysign(abs(A*B)**.2,A); v=m.copysign(abs(A*B/6)**.2,A)
def roots(f,a,b):
 xs=np.linspace(a,b,3000); return [brentq(f,x,y) for x,y in zip(xs,xs[1:]) if f(x)*f(y)<0]
def deriv(x):
 h=1e-6;return (val('EquationSystem',x+h)-val('EquationSystem',x-h))/(2*h)
tr={-2*pi:'разрыв; граница периода',0.:'разрыв; граница периода'}
for k in range(-3,0):tr[k*pi/2]='разрыв'
for k in range(-4,0):
 a=k*pi/2+0.001;b=(k+1)*pi/2-0.001
 for x in roots(lambda x:val('EquationSystem',x),a,b):tr[x]='нуль'
 for x in roots(deriv,a,b):tr[x]='экстремум'
lg={0.:'граница области (в системе x=0 относится к триг. ветви)',1.:'устранимый разрыв',m.exp(u):'нуль',m.exp(v):'экстремум'}
def inside(d):
 for a,b in zip(sorted(d),sorted(d)[1:]):d[(a+b)/2]='внутренняя точка'
 return d
inside(tr);inside(lg);lg[max(lg)*2]='внутренняя точка правого неограниченного интервала'
points={'EquationSystem':tr|lg}
for n in names:
 if n in ['Ln','Log2','Log3','Log5']:points[n]={-1:'вне области',0:'граница',.5:'внутренняя точка',1:'нуль',2:'внутренняя точка'}
 else:
  end=pi if n in ['Tan','Cot'] else 2*pi
  d={0.:'граница периода',end:'граница периода'}
  for k in range(int(end/(pi/2))+1):
   x=k*pi/2; y=val(n,x);d[x]='разрыв' if m.isnan(y) else ('нуль' if abs(y)<1e-14 else 'экстремум' if n in ['Sin','Cos','Sec','Csc'] else 'граница периода')
  if n in ['Tan','Cot']:d={x:r for x,r in d.items()}
  points[n]=inside(d)
# separate selected test points from extra stub lookup arguments
lookup={n:set(d) for n,d in points.items()}
for x in points['EquationSystem']:
 for n in (names[:6] if x<=0 else names[6:]):lookup[n].add(x)
lookup['Cos'] |= lookup['Tan']|lookup['Cot']|lookup['Sec'];lookup['Sin'] |= lookup['Tan']|lookup['Cot']|lookup['Csc']|{x+pi/2 for x in lookup['Cos']};lookup['Ln'] |= lookup['Log2']|lookup['Log3']|lookup['Log5']|{2.,3.,5.}
def fmt(y):return 'NaN' if m.isnan(y) else repr(y)
with (p/'reference-points.csv').open('w',encoding='utf-8',newline='') as f:
 w=csv.writer(f);w.writerow(['Function','X','Expected','Reason'])
 for n,d in points.items():
  for x,r in sorted(d.items()):w.writerow([n,x,fmt(val(n,x)),r])
for n,xs in lookup.items():
 for folder,values in [(out,xs),(out.parent/'selected',points[n])]:
  folder.mkdir(exist_ok=True)
  with (folder/(n+'.csv')).open('w') as f:
   for x in sorted(values):f.write(f'{x},{fmt(val(n,x))}\n')
print('trig',len(tr),'log',len(lg));print(sorted(tr.items()));print(sorted(lg.items()))
