# Bangunan futuristik (preview, nanti dipakai juga buat template mod)
import json,math
src=open('tools/gen.py').read(); exec(src[:src.index('# ---------- ISI RUANGAN')])
CARPET={'ruang':'light_gray','kantor':'cyan','kamar':'light_blue','lab':'white','toko':'yellow','pustaka':'brown','ruang':'lime','kafe':'orange','raja':'red'}
def modul(s,x,y,z,t):  # satu petak 3x3 berisi furnitur
    f=s.f
    if t in('ruang','raja'): f(x+1,y,z,'tv'); f(x,y,z+2,'sofa','north'); f(x+1,y,z+2,'sofa','north'); f(x+1,y,z+1,'meja'); f(x+2,y,z+2,'lampu_berdiri')
    elif t=='kantor': f(x,y,z,'komputer'); f(x,y,z+1,'kursi','north'); f(x+2,y,z,'komputer'); f(x+2,y,z+1,'kursi','north'); f(x+1,y,z+2,'pot_tanaman')
    elif t=='kamar': s.bed(x,y,z+1,'cyan'); f(x+1,y,z,'lampu_berdiri'); f(x+2,y,z,'lemari'); f(x+2,y,z+2,'komputer','west')
    elif t=='lab': f(x,y,z,'komputer'); f(x+1,y,z,'wastafel'); s.set(x+2,y,z,'brewing_stand'); f(x,y,z+1,'kursi','north'); s.set(x+2,y,z+2,'sea_lantern')
    elif t=='toko': f(x,y,z,'lemari'); f(x+1,y,z,'kulkas'); f(x+2,y,z,'lemari'); f(x+1,y,z+2,'meja'); f(x+2,y,z+2,'komputer','north')
    elif t=='pustaka': s.fill(x,y,z,x+2,y+2,z,'bookshelf'); f(x+1,y,z+2,'meja'); f(x,y,z+2,'kursi','east'); f(x+2,y,z+2,'kursi','west')
    elif t=='kafe': f(x+1,y,z+1,'meja'); f(x,y,z+1,'kursi','east'); f(x+2,y,z+1,'kursi','west'); f(x,y,z,'kompor')
    else:
        for i,j in ((0,0),(2,2)): f(x+i,y,z+j,'pot_tanaman')
        s.set(x+2,y,z,'azalea_leaves'); f(x,y,z+2,'sofa','north')
# ---------- furnitur baru ----------
T=lambda **k:k
furn('bak_mandi','Bak Mandi',T(a='quartz_block_side',b='light_blue_concrete',c='gold_block'),[box(0,0,0,16,2,16,'a'),box(0,2,0,2,9,16,'a'),box(14,2,0,16,9,16,'a'),box(2,2,0,14,9,2,'a'),box(2,2,14,14,9,16,'a'),box(2,2,2,14,7,14,'b'),box(7,9,14,9,14,16,'c')])
furn('toilet','Toilet',T(a='quartz_block_side',b='white_wool'),[box(4,0,4,12,6,12,'a'),box(3,6,2,13,8,12,'b'),box(3,6,12,13,17,16,'a')])
furn('cermin','Cermin Rias',T(a='gold_block',b='light_blue_concrete'),[box(0,0,8,16,11,16,'a'),box(3,11,14,13,28,16,'a'),box(4,12,13,12,27,14,'b')])
furn('kursi_mewah','Kursi Kerajaan',T(a='gold_block',b='red_wool'),[*legs(5,'a'),box(2,5,2,14,9,14,'b'),box(2,9,12,14,22,14,'b'),box(1,9,3,3,13,13,'a'),box(13,9,3,15,13,13,'a'),box(2,22,12,14,24,14,'a')])
furn('meja_rapat','Meja Marmer',T(a='gold_block',b='quartz_block_side'),[box(5,0,5,11,12,11,'a'),box(0,12,0,16,13,16,'a'),box(0,13,0,16,15,16,'b')])
furn('perapian','Perapian',T(a='quartz_block_side',b='black_concrete',c='orange_concrete'),[box(0,0,6,3,20,16,'a'),box(13,0,6,16,20,16,'a'),box(3,0,14,13,14,16,'b'),box(5,0,9,11,7,13,'c'),box(0,14,6,16,20,16,'a'),box(-1,20,5,17,22,16,'a')])
furn('piano','Piano',T(a='black_concrete',b='white_wool'),[*legs(9,'a',0),box(0,9,3,16,16,16,'a'),box(0,9,0,16,11,3,'b'),box(0,16,13,16,26,16,'a')])
furn('peti_harta','Peti Harta',T(a='dark_oak_planks',b='gold_block',c='emerald_block'),[box(1,0,3,15,9,13,'a'),box(1,9,3,15,11,13,'b'),box(3,11,5,13,13,11,'b'),box(6,13,6,9,15,9,'c')])
furn('zirah','Baju Zirah',T(a='iron_block',b='gold_block',c='red_wool'),[box(2,0,2,14,3,14,'b'),box(5,3,6,7,13,10,'a'),box(9,3,6,11,13,10,'a'),box(4,13,5,12,23,11,'a'),box(5,23,5,11,29,11,'a'),box(7,29,7,9,32,9,'c'),box(1,9,7,3,30,9,'b')])
furn('vas_emas','Vas Emas',T(a='gold_block',b='red_wool'),[box(5,0,5,11,2,11,'a'),box(3,2,3,13,10,13,'a'),box(6,10,6,10,14,10,'a'),box(4,14,4,12,19,12,'b')])

# ---------- tata ruang: tiap seperempat lantai = satu ruangan ----------
def ruangan(s,jenis,c,px,pz,y,sx,sz):
    k=1
    while (px+sx*(k+1),pz+sz*(k+1)) in c: k+=1
    if k<3: return
    X=Z=k; mx=mz=(k+1)//2; L=max(2,k//3)
    IZ='south' if sz<0 else 'north'; OZ='north' if sz<0 else 'south'; IX='east' if sx<0 else 'west'; OX='west' if sx<0 else 'east'
    def p(u,v,n,face=IZ):  # u,v = jarak dari tengah gedung
        x,z=px+sx*u,pz+sz*v
        if 1<u<=X and 1<v<=Z and (x,z) in c and (s.b.get((x,y,z)) is None or s.b[(x,y,z)][0].endswith('carpet')): s.set(x,y,z,n,facing=face) if n in F or n.endswith('stairs') else s.set(x,y,z,n)
    def karpet(w,r=2):
        for u in range(mx-r,mx+r+1):
            for v in range(mz-r,mz+r+1): p(u,v,w+'_carpet')
    def deret(items,v=Z):  # berjajar rapat di dinding luar
        for i,n in enumerate(items): p(mx-len(items)//2+i,v,n)
    def sisi(n,step=1,u=X):
        for v in range(2,Z,step): p(u,v,n,IX)
    warna={'tamu':'red','makan':'orange','tidur':'purple','mandi':'light_blue','rapat':'blue','pustaka':'brown','harta':'yellow','senjata':'gray','musik':'red','kantor':'cyan'}.get(jenis,'light_gray')
    for u in range(1,X+1):
        for v in range(1,Z+1): p(u,v,(('yellow' if u in(2,X-1) or v in(2,Z-1) else warna if (u//2+v//2)%2 else 'white'))+'_carpet')
    if X>=9:
        for u in (3,X-3):
            for v in (3,Z-3):
                for h in range(5): s.set(px+sx*u,y+h,pz+sz*v,'quartz_pillar')
                s.set(px+sx*u,y+3,pz+sz*v,'sea_lantern')
    if jenis=='tamu':
        karpet('red'); deret(['vas_emas','perapian','vas_emas'])
        for u in range(mx-L,mx+L+1): p(u,mz-2,'sofa',OZ); p(u,mz+2,'sofa',IZ); p(u,mz,'meja_rapat') if abs(u-mx)<L else None
        sisi('vas_emas',3); p(mx,Z-1,'kursi_mewah')
    elif jenis=='makan':
        deret(['kulkas','wastafel','kompor','lemari'])
        for u in range(mx-L,mx+L+1): p(u,mz,'meja_rapat'); p(u,mz-1,'kursi_mewah',OZ); p(u,mz+1,'kursi_mewah',IZ)
    elif jenis=='tidur':
        karpet('purple'); deret(['lampu_berdiri'])
        for u in (mx-1,mx,mx+1,mx+2):
            x,z=px+sx*u,(pz-Z+1 if sz<0 else pz+Z)
            if u<=X: s.bed(x,y,z,'red')
        for u in range(mx-2,mx+4): p(u,2,'peti_harta' if u%3==0 else 'vas_emas',OZ)
        p(mx-1,Z,'lampu_berdiri'); p(mx+2,Z,'lampu_berdiri'); sisi('lemari',2); p(mx,max(2,mz-2),'cermin',OZ)
    elif jenis=='mandi':
        for u in range(mx-1,mx+2):
            for v in range(Z-2,Z): p(u,v,'bak_mandi',IZ)
        deret(['vas_emas','toilet']); sisi('wastafel',2); sisi('cermin',3,X-1) if X>6 else None
        if X>=8:
            for u in range(mx-3,mx+3):
                for v in range(2,7):
                    edge=u in(mx-3,mx+2) or v in(2,6); s.set(px+sx*u,y,pz+sz*v,'quartz_slab' if edge else 'water')
    elif jenis=='rapat':
        karpet('blue',3)
        for v in range(mz-L,mz+L+1):
            p(mx,v,'meja_rapat'); p(mx-1,v,'kursi_mewah',OX); p(mx+1,v,'kursi_mewah',IX)
        p(mx,mz-L-1,'kursi_mewah',OZ); p(mx,mz+L+1,'kursi_mewah',IZ); sisi('lemari',3); deret(['vas_emas','perapian','vas_emas'])
    elif jenis=='pustaka':
        for u in range(2,X+1):
            for h in range(3):
                if (px+sx*u,pz+sz*Z) in c: s.set(px+sx*u,y+h,pz+sz*Z,'bookshelf')
        for v in range(2,Z,3):
            for u in range(mx,X+1):
                for h in range(2):
                    if (px+sx*u,pz+sz*v) in c: s.set(px+sx*u,y+h,pz+sz*v,'bookshelf')
        p(2,mz,'meja_rapat'); p(3,mz,'kursi_mewah',IX); p(2,mz+1,'lampu_berdiri')
    elif jenis=='harta':
        karpet('yellow'); deret(['peti_harta','vas_emas','peti_harta','vas_emas','peti_harta']); sisi('peti_harta',2)
        for u in range(3,X-1,3):
            for v in range(3,Z-1,3): p(u,v,'gold_block'); p(u+1,v,'peti_harta'); p(u,v+1,'emerald_block' if (u+v)%2 else 'vas_emas')
    elif jenis=='senjata':
        for u in range(2,X,2): p(u,Z,'zirah'); p(u,2,'zirah',OZ)
        sisi('zirah',2)
        for u in range(3,X-1,3):
            for v in range(4,Z-2,3): p(u,v,'zirah' if (u+v)%2 else 'peti_harta')
    elif jenis=='musik':
        karpet('red'); p(mx,Z-1,'piano'); p(mx,Z-2,'kursi',OZ)
        for u in range(mx-2,mx+3,2): p(u,2,'kursi_mewah',OZ)
        sisi('pot_tanaman',3)
    elif jenis=='kantor':
        deret(['lemari','lemari'])
        p(mx,mz,'komputer'); p(mx,mz-1,'kursi',OZ); p(mx+2,mz,'meja'); p(mx+2,mz-1,'kursi',OZ); sisi('pot_tanaman',4)
    elif jenis=='lab':
        deret(['wastafel','brewing_stand','komputer','brewing_stand'])
        for u in range(mx-1,mx+2): p(u,mz,'meja'); p(u,mz,'meja')
        sisi('lemari',3)
    elif jenis=='kafe':
        for u in (2,5):
            for v in (3,6): p(u,v,'meja'); p(u-1,v,'kursi',OX); p(u+1,v,'kursi',IX)
        deret(['kompor','wastafel','kulkas'])
    else:  # toko
        for v in range(3,Z,3):
            for u in range(mx-2,mx+2): p(u,v,'lemari')
        deret(['vas_emas','peti_harta','vas_emas']); p(2,2,'meja'); p(3,2,'komputer')
def lantai(s,c,px,pz,y,top,kinds):
    for x,z in c:  # sekat antar ruangan + pintu
        if (x==px or z==pz) and max(abs(x-px),abs(z-pz))>2:
            d=abs(x-px)+abs(z-pz)
            for h in range(y,top):
                if not (d in(4,5) and h<y+3): s.set(x,h,z,'gold_block' if h==top-1 else 'quartz_bricks')
    for k,(sx,sz) in zip(kinds,((-1,-1),(1,-1),(1,1),(-1,1))):
        ruangan(s,k,c,px,pz,y,sx,sz)
        xs=[x for x,z in c if sx*(x-px)>0 and sz*(z-pz)>0]; zs=[z for x,z in c if sx*(x-px)>0 and sz*(z-pz)>0]
        if xs: s.set((min(xs)+max(xs))//2,top-1,(min(zs)+max(zs))//2,'lampu_gantung',facing='south')
    k=1
    while all((px+i*(k+1),pz+j*(k+1)) in c for i in(-1,1) for j in(-1,1)): k+=1
    for x,z in c:  # galeri di sekeliling ruangan: karpet, patung, vas
        dx,dz=x-px,z-pz
        if max(abs(dx),abs(dz))>k and (x,y,z) not in s.b:
            if dx%4==0 and dz%4==0: s.set(x,y,z,['zirah','vas_emas','pot_tanaman','kursi_mewah'][(dx+dz)//4%4],facing='south')
            else: s.set(x,y,z,('red' if (dx+dz)%4 else 'yellow')+'_carpet')
    for i,(x,z) in enumerate(sorted(c)):
        dx,dz=abs(x-px),abs(z-pz)
        if min(dx,dz)>1 and (x,y,z) not in s.b and any(q not in c for q in ((x+1,z),(x-1,z),(x,z+1),(x,z-1))) and (x+z)%3==0:
            s.set(x,y,z,'vas_emas' if (x-z)%2 else 'pot_tanaman',facing='south')
RING=((-1,-1),(0,-1),(1,-1),(1,0),(1,1),(0,1),(-1,1),(-1,0))
def tangga(s,px,pz,y0,y1):  # tangga putar 3x3 yang bisa dinaiki
    for y in range(y0+1,y1+4):
        for dx,dz in RING: s.b.pop((px+dx,y,pz+dz),None)
    for y in range(y0+1,y1+4): s.set(px,y,pz,'quartz_pillar')
    for i,y in enumerate(range(y0+1,y1+1)):
        a,b=RING[i%8],RING[(i+1)%8]
        s.set(px+a[0],y,pz+a[1],'quartz_stairs',facing={(1,0):'east',(-1,0):'west',(0,1):'south',(0,-1):'north'}[(b[0]-a[0],b[1]-a[1])])
PLAN={'kantor':['kantor','rapat','kafe','mandi'],'ruang':['tamu','makan','tidur','mandi'],'kamar':['tidur','tidur','mandi','tamu'],'lab':['lab','lab','kantor','rapat'],'toko':['toko','toko','kafe','toko'],'pustaka':['pustaka','pustaka','rapat','tamu'],'kafe':['kafe','makan','musik','mandi']}
RAJA=[['rapat','rapat','tamu','kantor'],['makan','makan','musik','mandi'],['pustaka','pustaka','rapat','tamu'],['harta','harta','senjata','senjata'],['tamu','musik','tidur','mandi'],['tidur','tidur','mandi','mandi'],['tidur','makan','tidur','mandi'],['tidur','mandi','tamu','harta'],['rapat','pustaka','musik','tamu']]
def tower(name,floors,inside,types,wall='white_concrete',glass='light_blue_stained_glass',accent='cyan_concrete',H=5,crown=12,extra=None):
    """inside(n,x,z) -> True kalau (x,z) relatif pusat termasuk denah lantai n"""
    s=S(); R=30; E=set()
    cells=lambda n:{(x,z) for x in range(-R,R+1) for z in range(-R,R+1) if inside(n,x,z)}
    def ext(x,y,z,b): s.set(x+R,y,z+R,b); E.add((x+R,y,z+R))
    for n in range(floors):
        c=cells(n); b=n*H; t=types[n%len(types)]
        edge={(x,z) for x,z in c if any((x+a,z+d) not in c for a,d in ((1,0),(-1,0),(0,1),(0,-1)))}
        for x,z in c: s.set(x+R,b,z+R,'smooth_quartz')
        for x,z in edge:
            ext(x,b,z,'sea_lantern' if n%4==2 else accent if n%4==0 else wall)
            for y in range(b+1,b+H): ext(x,y,z,wall if (x+z)%6==0 else glass)
        inner=c-edge
        for x,z in inner: s.set(x+R,b+1,z+R,CARPET[t]+'_carpet')
        ic={(x+R,z+R) for x,z in inner}
        for px in ((-9,9) if name=='kembar' else (0,)):
            lantai(s,{q for q in ic if name!='kembar' or (q[0]-R)*px>0},px+R,R,b+1,b+H,PLAN[t])
        # atap/teras di bagian yang tidak tertutup lantai atas
        up=cells(n+1) if n+1<floors else set()
        for x,z in c-up:
            ext(x,b+H,z,'light_blue_concrete' if (x,z) in edge else 'smooth_quartz')
            pass
    for y in range(floors*H+1,floors*H+crown): ext(0,y,0,'iron_bars' if y%6 else 'sea_lantern')
    ext(0,floors*H+crown,0,'sea_lantern')
    if extra: extra(s,ext,R)
    for z in range(-R,R+1):  # pintu selatan
        if inside(0,0,z) and not inside(0,0,z+1):
            for x in (-1,0,1):
                for y in (1,2,3): s.b.pop((x+R,y,z+R),None); s.b.pop((x+R,y,z-1+R),None)
    # geser ke nol
    for px in ((-9,9) if name=='kembar' else (0,)): tangga(s,px+R,R,0,(floors-1)*H)
    mx=min(p[0] for p in s.b); mz=min(p[2] for p in s.b)
    OUT[name]=({(x-mx,y,z-mz):v for (x,y,z),v in s.b.items()},{(x-mx,y,z-mz) for x,y,z in E})
OUT={}
sq=lambda r,p=4:(lambda x,z:abs(x/r)**p+abs(z/r)**p<=1)
def twist(n,x,z):
    return sq(8,40)(x-((n//3)%4 in(1,2))*2,z-((n//3)%4 in(2,3))*2)
tower('pelintir',20,twist,['kantor','ruang','kamar','kafe','lab'],glass='cyan_stained_glass')
tower('jarum',26,lambda n,x,z:max(abs(x),abs(z))<=8-n//5,['kantor','kantor','ruang','kamar','ruang'],crown=24)
tower('bertingkat',14,lambda n,x,z:max(abs(x),abs(z))<=9-(n//4)*2,['toko','kantor','ruang','kamar','ruang'],accent='light_blue_concrete')
tower('kembar',17,lambda n,x,z:(abs(abs(x)-9)<=5 and abs(z)<=5) or (n in(8,13) and abs(x)<=6 and abs(z)<=3),['ruang','kamar','kantor','lab'],glass='blue_stained_glass')
tower('lengkung',12,lambda n,x,z:abs(x)<=9 and abs(z-((n//2)%3-1)*3)<=6,['kamar','ruang','ruang'])
tower('pod',3,lambda n,x,z:sq(7,40)(x-(n-1)*2,z),['ruang','kamar','ruang'],crown=5,accent='orange_concrete')
tower('mal',3,lambda n,x,z:sq(12,40)(x,z),['toko','kafe','ruang'],H=6,crown=4,accent='yellow_concrete')
tower('labkubah',4,lambda n,x,z:max(abs(x),abs(z))<=(11,9,7,4)[n],['lab','lab','pustaka','ruang'],glass='cyan_stained_glass',crown=8)

tower('mini',11,lambda n,x,z:sq(5,40)(x,z),['ruang','kamar','kantor','toko','ruang'],glass='blue_stained_glass',crown=9)
# ---------- ISTANA: kastil gotik berbahan modern ----------
def kastil():
    s=S(); E=set(); C=50; W='smooth_quartz'; G='gold_block'; P='quartz_pillar'; RF='blue_concrete'; RL='light_blue_concrete'; GL='light_blue_stained_glass'; L='sea_lantern'
    def ext(x,y,z,b):
        if abs(x)<=50 and abs(z)<=50: s.set(x+C,y,z+C,b); E.add((x+C,y,z+C))
    okt=lambda x,z,r: max(abs(x),abs(z))<=r and abs(x)+abs(z)<=r*1.38
    bulat=lambda x,z,r: x*x+z*z<=r*r+r
    def cells(sh,r): return {(x,z) for x in range(-r,r+1) for z in range(-r,r+1) if sh(x,z,r)}
    def tepi(c): return {(x,z) for x,z in c if any((x+a,z+d) not in c for a,d in ((1,0),(-1,0),(0,1),(0,-1)))}
    def pucuk(x,y,z,h):
        for j in range(h): ext(x,y+j,z,G if j<2 or j==h-2 else 'iron_bars')
        ext(x,y+h,z,L)
    def parapet(cx,cz,y,sh,r):  # lis emas, gerigi, pinakel
        luar=tepi(cells(sh,r+1))
        for i,(x,z) in enumerate(sorted(luar,key=lambda p:math.atan2(p[1],p[0]))):
            ext(cx+x,y,cz+z,G if i%2 else W)
            if i%6==0: ext(cx+x,y+1,cz+z,P); ext(cx+x,y+2,cz+z,'chiseled_quartz_block'); pucuk(cx+x,y+3,cz+z,3)
            elif i%2: ext(cx+x,y+1,cz+z,W)
    def atap(cx,cz,y,R,H):  # atap kerucut berlapis: sirip, pucuk kecil, gelang emas
        for h in range(H):
            r=R*(1-h/H)**1.15; nx=R*(1-(h+1)/H)**1.15
            for x in range(-R,R+1):
                for z in range(-R,R+1):
                    d=math.hypot(x,z)
                    if nx-1.2<d<=r+.4: ext(cx+x,y+h,cz+z,G if h==0 or h==int(H*.3) or h==int(H*.62) else RL if int((math.atan2(z,x)+4)*4/math.pi*2)%4==0 else RF)
        for k in range(8):
            a=k*math.pi/4; hh=int(H*(.55 if k%2==0 else .34))
            for h in range(hh):
                d=(R+1.6)*(1-h/(hh*1.7)); x,z=cx+round(d*math.cos(a)),cz+round(d*math.sin(a))
                ext(x,y+h,z,W if h<hh-2 else RL)
            pucuk(x,y+hh,z,max(3,R//2))
        pucuk(cx,y+H-1,cz,max(5,R))
    def badan(cx,cz,y0,y1,sh,r,tinggi,jenis,isi=True):
        c=cells(sh,r); t=tepi(c); n=0
        for b in range(y0,y1,tinggi):
            top=min(b+tinggi,y1)
            for x,z in c: s.set(cx+x+C,b,cz+z+C,'polished_diorite' if (x//2+z//2)%2 else W)
            for x,z in t:
                a=math.atan2(z,x); u=int(round((a+math.pi)*r))%7
                ext(cx+x,b,cz+z,G)
                for y in range(b+1,top):
                    hh=y-b
                    win=(u in(2,4) and 2<=hh<=top-b-3) or (u==3 and 2<=hh<=top-b-2)
                    ext(cx+x,y,cz+z,GL if win else W)
                if u==0:  # pilaster menonjol
                    ox,oz=cx+x+round(math.cos(a)),cz+z+round(math.sin(a))
                    for y in range(b,top): ext(ox,y,oz,P)
                    ext(ox,top,oz,'chiseled_quartz_block')
                if u==3 and n%2==0: ext(cx+x+round(math.cos(a)),top-1,cz+z+round(math.sin(a)),L)
            dalam=c-t
            if isi:
                p=RAJA[(n+{19:0,47:4,68:7}.get(y0,0))%9] if (cx,cz)==(0,0) else [['tamu','senjata','tidur','mandi'],['pustaka','rapat','harta','tamu'],['tidur','mandi','musik','makan']][n%3]
                lantai(s,{(cx+x+C,cz+z+C) for x,z in dalam},cx+C,cz+C,b+1,top,p)
            n+=1
        for x,z in c: ext(cx+x,y1,cz+z,W)
        if isi and (cx,cz)!=(0,0): tangga(s,cx+C,cz+C,y0-1 if y0==1 else y0,b)
    # fondasi bertingkat & aula takhta oktagon
    for x,z in cells(okt,48): ext(x,0,z,W if not okt(x,z,46) else 'polished_diorite')
    badan(0,0,1,19,okt,43,18,['raja'],False)
    parapet(0,0,19,okt,43)
    for x,z in cells(okt,41):  # motif atap aula
        o=max(abs(x),abs(z),(abs(x)+abs(z))/1.38); k=int((math.atan2(z,x)+math.pi)*16/math.pi)
        ext(x,19,z,G if int(o)%7==0 else RF if k%4==0 else RL if (k%2==0 and int(o)%7==3) else W)
        if int(o)==35 and (x+z)%5==0: ext(x,20,z,P); pucuk(x,21,z,3)
    # menara utama 3 undakan
    for y0,y1,r in ((19,47,21),(47,68,16),(68,82,11)):
        badan(0,0,y0,y1,okt,r,7,['ruang','pustaka','kamar','lab','kantor','kafe']); parapet(0,0,y1,okt,r)
    atap(0,0,83,11,46)
    for x,z in ((13,13),(-13,13),(13,-13),(-13,-13)):
        badan(x,z,47,72,bulat,4,7,['ruang'],False); parapet(x,z,72,bulat,4); atap(x,z,73,5,22)
    # 8 menara bundar
    for cx,cz,r,h in ((33,33,8,50),(-33,33,8,50),(33,-33,8,50),(-33,-33,8,50),(41,0,6,38),(-41,0,6,38),(0,-41,6,38),(20,-12,5,54),(-20,-12,5,54)):
        badan(cx,cz,1,h,bulat,r,7,['kantor','kamar','ruang','lab','toko']); parapet(cx,cz,h,bulat,r); atap(cx,cz,h+1,r+1,r*3+4)
    for k in range(4):  # penopang layang
        sx,sz=((1,1),(-1,1),(1,-1),(-1,-1))[k]
        for i in range(18):
            d=29-i*.75; y=36+int(14*math.sin(i/17*math.pi/2))
            for j in (0,1,2): ext(round(sx*d),y+j,round(sz*d),G if j==2 else W)
    # gerbang: menara kembar, lengkung runcing, jendela mawar
    for x in (-13,13):
        badan(x,42,1,34,bulat,6,7,['toko','ruang']); parapet(x,42,34,bulat,6); atap(x,42,35,7,24)
    for x in range(-7,8):
        atas=30-abs(x)
        for y in range(1,atas+1):
            q=x*x+(y-22)**2
            ext(x,y,44,G if 20<q<=30 or (q<=20 and (x==0 or y==22 or abs(x)==abs(y-22))) else GL if q<=20 else W)
        ext(x,atas+1,44,G); 
        if x%3==0: pucuk(x,atas+2,44,4)
    for x in range(-5,6):
        for y in range(1,15-abs(x)):
            for z in range(39,49): s.b.pop((x+C,y,z+C),None); E.discard((x+C,y,z+C))
        for z in (44,45): ext(x,15-abs(x),z,G)
    for x in (-7,7):
        for y in range(8,17): ext(x,y,45,'red_wool' if abs(x)==7 else W)
    # interior aula: karpet, pilar, kursi, panggung, takhta
    for x,z in cells(okt,41):
        g=(x%8==0 or z%8==0)
        s.set(x+C,1,z+C,'red_carpet' if abs(x)<=3 else 'yellow_carpet' if g else 'white_carpet')
    for z in (-24,-16,-8,8,16,24):
        for x in (-28,-13,13,28):
            s.fill(x+C,1,z+C,x+1+C,17,z+1+C,P); s.fill(x+C,17,z+C,x+1+C,17,z+1+C,G); s.set(x+C,9,z-1+C,L)
        s.set(C,17,z+C,'lampu_gantung',facing='south')
    for z in range(-6,30,3):
        for x in (5,7,9,17,19,21,23):
            for q in (x,-x): s.f(q+C,1,z+C,'kursi','north')
    s.fill(C-13,1,C-39,C+13,8,C-26,W); s.walls(C-13,8,C-39,C+13,8,C-26,G)
    for i in range(8):  # tangga kerajaan naik 8
        z=C-18-i
        s.fill(C-7,1,z,C+7,i+1,z,W)
        for x in range(-7,8): s.set(x+C,i+1,z,'quartz_stairs',facing='north'); 
        for x in range(-2,3): s.set(x+C,i+2,z,'red_carpet')
        for x in (-8,8): s.fill(x+C,1,z,x+C,i+2,z,G)
    s.fill(C-4,9,C-37,C+4,9,C-31,G); s.f(C,10,C-35,'takhta')
    s.fill(C-6,9,C-39,C+6,17,C-39,G); s.fill(C-3,9,C-38,C+3,15,C-38,'red_wool'); s.fill(C-2,9,C-38,C+2,13,C-38,'gold_block')
    for x in (-11,-8,8,11): s.set(x+C,14,C-38,'red_wall_banner',facing='south'); s.f(x+C,9,C-34,'zirah'); s.f(x+C,9,C-29,'vas_emas')
    for x in (-5,5): s.f(x+C,10,C-34,'lampu_berdiri'); s.f(x+C,9,C-28,'kursi_mewah')
    for z in range(-14,34,6):
        for x in (-35,35): s.f(x+C,1,z+C,'zirah'); s.f(x+C,1,z+3+C,'vas_emas')
    tangga(s,C-8,C,0,75)
    OUT['istana']=(s.b,{p for p in E if p in s.b})
kastil()
exec(open('tools/ekspor.py').read())
