# Generator furnitur 3D + template bangunan Ibu Kota Takhta. Jalankan dari root project: python3 tools/gen.py
import json, os, struct, gzip
R='src/main/resources/'; A=R+'assets/battleworld/'; D=R+'data/battleworld/'
def dump(p,o):
    os.makedirs(os.path.dirname(p),exist_ok=True); open(p,'w').write(json.dumps(o))

# ---------- FURNITUR (depan model = utara) ----------
def box(x,y,z,X,Y,Z,t): return {"from":[x,y,z],"to":[X,Y,Z],"faces":{f:{"texture":"#"+t} for f in ("north","south","east","west","up","down")}}
def legs(h,t,i=2): return [box(x,0,z,x+2,h,z+2,t) for x in (i,14-i) for z in (i,14-i)]
F={}
def furn(n,label,tex,els): F[n]=(label,tex,els)
furn('sofa','Sofa',{'a':'cyan_wool','b':'dark_oak_planks'},[*legs(2,'b',0),box(0,2,0,16,7,16,'a'),box(0,7,11,16,16,16,'a'),box(1,7,1,15,9,11,'a')])
furn('kursi','Kursi',{'a':'oak_planks','b':'red_wool'},[*legs(7,'a'),box(2,7,2,14,9,14,'b'),box(2,9,12,14,19,14,'a')])
furn('meja','Meja',{'a':'dark_oak_planks','b':'stripped_oak_log'},[*legs(13,'a',1),box(0,13,0,16,16,16,'b')])
furn('komputer','Meja Komputer',{'a':'smooth_stone','b':'black_concrete','c':'light_blue_concrete'},[*legs(11,'a',0),box(0,11,0,16,13,16,'a'),box(7,13,11,9,16,13,'b'),box(1,16,10,15,26,13,'b'),box(2,17,9.8,14,25,10,'c'),box(3,13,3,13,14,8,'b')])
furn('tv','Televisi',{'a':'dark_oak_planks','b':'black_concrete','c':'light_blue_concrete'},[box(0,0,6,16,7,16,'a'),box(6,7,11,10,9,13,'b'),box(-6,9,11,22,24,13,'b'),box(-5,10,10.8,21,23,11,'c')])
furn('kulkas','Kulkas',{'a':'iron_block','b':'black_concrete'},[box(1,0,2,15,30,16,'a'),box(1,19,1.8,15,20,2,'b'),box(3,21,1,4,27,2,'b'),box(3,10,1,4,17,2,'b')])
furn('kompor','Kompor',{'a':'iron_block','b':'black_concrete','c':'orange_concrete'},[box(0,0,0,16,14,16,'a'),box(0,14,0,16,15,16,'b'),box(2,15,2,6,15.5,6,'c'),box(10,15,2,14,15.5,6,'c'),box(2,15,9,6,15.5,13,'c'),box(10,15,9,14,15.5,13,'c'),box(3,3,-0.2,13,10,0,'b')])
furn('wastafel','Wastafel',{'a':'quartz_block_side','b':'light_blue_concrete','c':'iron_block'},[box(0,0,1,16,12,16,'a'),box(0,12,1,16,15,4,'a'),box(0,12,12,16,15,16,'a'),box(0,12,4,3,15,12,'a'),box(13,12,4,16,15,12,'a'),box(3,12,4,13,13,12,'b'),box(7,15,13,9,20,15,'c'),box(7,19,8,9,20,13,'c')])
furn('lemari','Lemari',{'a':'dark_oak_planks','b':'oak_planks','c':'gold_block'},[box(0,0,4,16,32,16,'a'),box(1,1,3,7.5,31,4,'b'),box(8.5,1,3,15,31,4,'b'),box(6,14,2,7,19,3,'c'),box(9,14,2,10,19,3,'c')])
furn('lampu_berdiri','Lampu Berdiri',{'a':'black_concrete','b':'glowstone'},[box(4,0,4,12,1,12,'a'),box(7,1,7,9,18,9,'a'),box(3,18,3,13,27,13,'b')])
furn('pot_tanaman','Pot Tanaman',{'a':'terracotta','b':'azalea_leaves','c':'oak_log'},[box(4,0,4,12,8,12,'a'),box(7,8,7,9,13,9,'c'),box(2,12,2,14,22,14,'b'),box(4,22,4,12,25,12,'b')])
furn('lampu_gantung','Lampu Gantung',{'a':'gold_block','b':'sea_lantern'},[box(7,6,7,9,16,9,'a'),box(1,4,7,15,6,9,'a'),box(7,4,1,9,6,15,'a'),*[box(x,0,z,x+4,4,z+4,'b') for x,z in ((0,6),(12,6),(6,0),(6,12),(6,6))]])
furn('takhta','Takhta Raja',{'a':'gold_block','b':'red_wool','c':'emerald_block'},[box(-4,0,-2,20,3,16,'a'),box(0,3,1,16,9,14,'b'),box(-4,3,1,0,14,14,'a'),box(16,3,1,20,14,14,'a'),box(-2,3,14,18,28,16,'a'),box(1,9,13.5,15,25,14,'b'),box(2,28,14,14,32,16,'a'),box(6,26,13,10,30,14,'c'),box(-4,14,1,0,17,4,'c'),box(16,14,1,20,17,4,'c')])
lang=json.load(open(A+'lang/en_us.json'))
for n,(label,tex,els) in F.items():
    t={k:'minecraft:block/'+v for k,v in tex.items()}; t['particle']=t['a']
    dump(A+f'models/block/{n}.json',{"parent":"minecraft:block/block","textures":t,"elements":els})
    dump(A+f'blockstates/{n}.json',{"variants":{f"facing={d}":{"model":f"battleworld:block/{n}","y":y} for d,y in (('north',0),('east',90),('south',180),('west',270))}})
    dump(A+f'items/{n}.json',{"model":{"type":"minecraft:model","model":f"battleworld:block/{n}"}})
    dump(D+f'loot_table/blocks/{n}.json',{"type":"minecraft:block","pools":[{"rolls":1,"entries":[{"type":"minecraft:item","name":"battleworld:"+n}]}]})
    lang['block.battleworld.'+n]=label
json.dump(lang,open(A+'lang/en_us.json','w'),indent=1)

# ---------- TEMPLATE ----------
class S:
    def __init__(s): s.b={}
    def set(s,x,y,z,n,**p):
        if ':' not in n: n=('battleworld:' if n in F else 'minecraft:')+n
        if n=='minecraft:air': s.b.pop((x,y,z),None)
        else: s.b[(x,y,z)]=(n,tuple(sorted((k,str(v)) for k,v in p.items())))
    def fill(s,x,y,z,X,Y,Z,n,**p):
        for i in range(x,X+1):
            for j in range(y,Y+1):
                for k in range(z,Z+1): s.set(i,j,k,n,**p)
    def walls(s,x,y,z,X,Y,Z,n):
        for a in ((x,y,z,X,Y,z),(x,y,Z,X,Y,Z),(x,y,z,x,Y,Z),(X,y,z,X,Y,Z)): s.fill(*a,n)
    def f(s,x,y,z,n,face='south'): s.set(x,y,z,n,facing=face)
    def door(s,x,y,z):
        for h,dy in (('lower',0),('upper',1)): s.set(x,y+dy,z,'dark_oak_door',facing='north',half=h,hinge='left')
    def bed(s,x,y,z,c='red'):  # kepala ke utara
        s.set(x,y,z,c+'_bed',facing='north',part='foot'); s.set(x,y,z-1,c+'_bed',facing='north',part='head')
    def save(s,name):
        OUT[name]=s.b
        xs,ys,zs=zip(*s.b); size=[max(xs)+1,max(ys)+1,max(zs)+1]
        pal=[]; idx={}; blocks=[]
        for pos,v in sorted(s.b.items(),key=lambda e:(e[0][1],e[0])):
            if v not in idx: idx[v]=len(pal); pal.append(v)
            blocks.append((pos,idx[v]))
        st=lambda v:struct.pack('>H',len(v.encode()))+v.encode()
        tag=lambda t,n:bytes([t])+st(n)
        il=lambda l:b'\x03'+struct.pack('>i',len(l))+b''.join(struct.pack('>i',i) for i in l)
        o=tag(10,'')+tag(3,'DataVersion')+struct.pack('>i',3955)+tag(9,'size')+il(size)
        o+=tag(9,'palette')+b'\x0a'+struct.pack('>i',len(pal))
        for n,p in pal:
            o+=tag(8,'Name')+st(n)
            if p: o+=tag(10,'Properties')+b''.join(tag(8,k)+st(v) for k,v in p)+b'\0'
            o+=b'\0'
        o+=tag(9,'blocks')+b'\x0a'+struct.pack('>i',len(blocks))
        for pos,i in blocks: o+=tag(9,'pos')+il(pos)+tag(3,'state')+struct.pack('>i',i)+b'\0'
        o+=tag(9,'entities')+b'\x0a'+struct.pack('>i',0)+b'\0'
        p=D+f'structure/takhta/{name}.nbt'; os.makedirs(os.path.dirname(p),exist_ok=True); gzip.open(p,'wb').write(o)

# ---------- ISI RUANGAN (area dalam x0..x1, z0..z1; pintu di selatan) ----------
def living(s,x0,y,z0,x1,z1):
    m=(x0+x1)//2
    s.fill(m-1,y,z0+2,m+1,y,z0+3,'light_gray_carpet'); s.f(m,y,z0,'tv')
    for dx in (-1,0,1): s.f(m+dx,y,z0+4,'sofa','north')
    s.f(x0,y,z0,'lampu_berdiri'); s.f(x1,y,z0,'pot_tanaman')
def kitchen(s,x0,y,z0,x1,z1):
    for i,n in enumerate(['kulkas','wastafel','kompor','meja']): s.f(x0,y,z0+i,n,'east')
    s.f(x1-1,y,z0+2,'meja'); s.f(x1-1,y,z0+1,'kursi'); s.f(x1-1,y,z0+3,'kursi','north'); s.f(x1,y,z0,'pot_tanaman')
def bedroom(s,x0,y,z0,x1,z1):
    for x in (x0+1,x1-1): s.bed(x,y,z0+1,'cyan'); s.f(x+1 if x==x0+1 else x-1,y,z0,'lampu_berdiri')
    s.f((x0+x1)//2,y,z0,'lemari'); s.f(x0,y,z0+4,'komputer','east'); s.f(x0+1,y,z0+4,'kursi','west'); s.f(x1,y,z0+4,'pot_tanaman')
def office(s,x0,y,z0,x1,z1):
    for z in (z0+1,z0+4):
        for x in range(x0+1,x1,2): s.f(x,y,z,'komputer'); s.f(x,y,z+1,'kursi','north')
    s.f(x0,y,z1,'pot_tanaman'); s.f(x1,y,z1,'pot_tanaman')
def cafe(s,x0,y,z0,x1,z1):
    for x in range(x0+1,x1): s.set(x,y,z0+2,'smooth_quartz_slab',type='top')
    for i,x in enumerate(range(x0+1,x1,2)): s.f(x,y,z0,['kulkas','kompor','wastafel'][i%3])
    for x in (x0+1,x1-1):
        s.f(x,y,z0+5,'meja'); s.f(x,y,z0+4,'kursi'); s.f(x,y,z0+6,'kursi','north')
def clinic(s,x0,y,z0,x1,z1):
    for x in range(x0+1,x1,3): s.bed(x,y,z0+1,'white'); s.f(x+1,y,z0,'lemari')
    s.f(x0,y,z0+5,'komputer','east'); s.f(x0+1,y,z0+5,'kursi','west'); s.f(x1,y,z0+5,'wastafel','west'); s.set(x1,y,z0+3,'brewing_stand')
def library(s,x0,y,z0,x1,z1):
    for x in range(x0,x1+1):
        if x%3: s.fill(x,y,z0,x,y+2,z0,'bookshelf')
    for z in range(z0+2,z1-1):
        s.fill(x0,y,z,x0,y+2,z,'bookshelf'); s.fill(x1,y,z,x1,y+2,z,'bookshelf')
    m=(x0+x1)//2
    for x in (m-1,m,m+1): s.f(x,y,z0+4,'meja'); s.f(x,y,z0+3,'kursi'); s.f(x,y,z0+5,'kursi','north')

def building(name,w,d,rooms,wall,trim,glass,roof):
    s=S(); H=5
    s.fill(0,0,0,w-1,0,d-1,'smooth_stone')
    for n,room in enumerate(rooms):
        b=n*H; y=b+1
        s.fill(1,b,1,w-2,b,d-2,'spruce_planks' if n else 'polished_andesite')
        s.walls(0,y,0,w-1,y+H-2,d-1,wall); s.walls(0,b+H,0,w-1,b+H,d-1,trim)
        for x in range(2,w-2):
            if x%4!=1: s.fill(x,y+1,0,x,y+2,0,glass); s.fill(x,y+1,d-1,x,y+2,d-1,glass)
        for z in range(2,d-2):
            if z%4!=1: s.fill(0,y+1,z,0,y+2,z,glass); s.fill(w-1,y+1,z,w-1,y+2,z,glass)
        for x in (0,w-1):
            for z in (0,d-1): s.fill(x,y,z,x,b+H,z,trim)
        s.fill(1,b+H,1,w-2,b+H,d-2,roof)
        for x,z in ((3,3),(w-4,3),(3,d-4),(w-4,d-4)): s.set(x,b+H,z,'sea_lantern')
        room(s,1,y,1,w-2,d-2); s.f(w//2,b+H-1,d//2,'lampu_gantung')
    for n in range(len(rooms)-1):  # tangga panjat antar lantai
        for y in range(n*H+1,n*H+H+2): s.set(w-2,y,d-2,'ladder',facing='west')
    m=w//2; s.fill(m,1,d-1,m,3,d-1,'air'); s.door(m,1,d-1); s.fill(m-2,4,d-1,m+2,4,d-1,trim)
    top=len(rooms)*H
    s.walls(0,top+1,0,w-1,top+1,d-1,trim)
    if len(rooms)>3:  # mahkota gedung tinggi
        s.walls(3,top+1,3,w-4,top+3,d-4,glass); s.fill(3,top+4,3,w-4,top+4,d-4,trim)
        s.fill(m,top+5,d//2,m,top+9,d//2,'iron_bars'); s.set(m,top+10,d//2,'sea_lantern')
    elif name.startswith('rumah') or name in ('kafe','pustaka'):  # atap pelana
        st={'rumah_a':'dark_oak','rumah_b':'brick','kafe':'spruce','pustaka':'dark_oak'}[name]
        for i in range((d+1)//2):
            y=top+1+i; a,b=i,d-1-i
            for x in range(w):
                if a<b: s.set(x,y,a,st+'_stairs',facing='south'); s.set(x,y,b,st+'_stairs',facing='north')
                else: s.set(x,y,a,st+'_slab',type='bottom')
            for x in (0,w-1):
                if b-a>1: s.fill(x,y,a+1,x,y,b-1,wall)
    else:  # taman atap
        for x,z in ((2,2),(w-3,2),(2,d-3)): s.f(x,top+1,z,'pot_tanaman')
        for x in range(4,w-4): s.f(x,top+1,3,'sofa')
    s.save(name)

building('rumah_a',11,11,[living,bedroom],'white_concrete','dark_oak_planks','glass_pane','smooth_stone')
building('rumah_b',11,11,[kitchen,living,bedroom],'calcite','stripped_spruce_log','glass_pane','dark_oak_planks')
building('apartemen',13,11,[living,kitchen,bedroom,living,bedroom],'smooth_quartz','gray_concrete','light_blue_stained_glass_pane','smooth_quartz')
building('kantor',13,13,[living]+[office]*7,'light_gray_concrete','polished_deepslate','cyan_stained_glass','smooth_stone')
building('kafe',13,11,[cafe,kitchen],'bricks','dark_oak_planks','glass_pane','spruce_planks')
building('klinik',13,11,[clinic,office],'white_concrete','light_blue_concrete','glass_pane','smooth_quartz')
building('pustaka',13,13,[library,library],'stone_bricks','polished_andesite','glass_pane','dark_oak_planks')

# ---------- TAMAN ----------
s=S(); s.fill(0,0,0,12,0,12,'grass_block'); s.fill(5,0,0,7,0,12,'smooth_stone'); s.fill(0,0,5,12,0,7,'smooth_stone')
s.fill(3,0,3,9,0,9,'smooth_quartz'); s.walls(3,1,3,9,1,9,'smooth_quartz'); s.fill(4,1,4,8,1,8,'water',level=0)
s.fill(6,1,6,6,3,6,'quartz_pillar'); s.set(6,4,6,'sea_lantern')
for x,z in ((1,1),(11,1),(1,11),(11,11)):
    s.fill(x,1,z,x,3,z,'oak_log'); s.fill(x-1,3,z-1,x+1,4,z+1,'azalea_leaves',persistent='true'); s.fill(x,3,z,x,3,z,'oak_log')
for x in (3,9): s.f(x,1,1,'sofa'); s.f(x,1,11,'sofa','north')
s.save('taman')

# ---------- menara bulat & lab kubah ----------
def circ(s,cx,cz,y,r,n,shell=True,**p):
    for x in range(cx-r,cx+r+1):
        for z in range(cz-r,cz+r+1):
            q=(x-cx)**2+(z-cz)**2
            if q<=r*r+r and (not shell or q>(r-1)**2+(r-1)): s.set(x,y,z,n,**p)
def round_(name,rooms,wall,trim,glass,dome):
    s=S(); H=5; c=7
    for n,room in enumerate(rooms):
        b=n*H; circ(s,c,c,b,7,'polished_andesite' if not n else 'spruce_planks',False)
        for y in range(b+1,b+H): circ(s,c,c,y,7,glass if y in (b+2,b+3) else wall)
        circ(s,c,c,b+H,7,trim)
        room(s,3,b+1,3,11,11); s.f(c,b+H-1,c,'lampu_gantung')
        for y in range(b+1,b+H+1): s.set(12,y,c,'ladder',facing='west'); s.set(13,y,c,wall)
    top=len(rooms)*H
    for i,r in enumerate((7,7,6,5,4,2)): circ(s,c,c,top+1+i,r,dome,r>2)
    s.fill(c,top+7,c,c,top+10,c,'iron_bars'); s.set(c,top+11,c,'sea_lantern')
    s.fill(c,1,13,c,3,14,'air'); s.door(c,1,14); s.save(name)
round_('menara',[living,office,library,office,living,bedroom],'white_concrete','light_blue_concrete','light_blue_stained_glass','cyan_stained_glass')
round_('lab',[clinic,office],'smooth_quartz','cyan_concrete','cyan_stained_glass','light_blue_stained_glass')

# ---------- ISTANA 71 x 88 ----------
s=S(); W='smooth_quartz'; G='gold_block'; C=35
s.fill(0,0,0,70,0,87,'grass_block')
s.fill(3,1,1,67,3,45,W); s.walls(3,3,1,67,3,45,G)              # podium
for i in range(3): s.fill(24,1,46+i,46,3-i,46+i,'quartz_block')  # tangga depan
def arch(x,y0,z,h,half,axis,n):  # bukaan lengkung runcing
    for d in range(-half,half+1):
        top=y0+h-max(0,abs(d)*2-1)
        for y in range(y0,top+1):
            s.set(x+d,y,z,n) if axis=='x' else s.set(x,y,z+d,n)
        s.set(x+d,top+1,z,G) if axis=='x' else s.set(x,top+1,z+d,G)
def block(x,z,X,Z,h):
    s.walls(x,4,z,X,h,Z,W); s.walls(x,h,z,X,h,Z,G); s.fill(x,h+1,z,X,h+1,Z,W)
    for i in range(x,X+1,2): s.set(i,h+2,z,'quartz_block'); s.set(i,h+2,Z,'quartz_block')
block(5,12,15,36,13); block(55,12,65,36,13); block(15,7,55,39,20)
for x in (19,25,45,51):
    for y0 in (5,13): arch(x,y0,39,5,1,'x','light_blue_stained_glass'); arch(x,y0,7,5,1,'x','light_blue_stained_glass')
for z in (13,19,27,33):
    for y0 in (13,):
        arch(15,y0,z,5,1,'z','light_blue_stained_glass'); arch(55,y0,z,5,1,'z','light_blue_stained_glass')
for x in (8,12,58,62): arch(x,5,36,6,1,'x','light_blue_stained_glass')
for z in (17,24,31): arch(5,5,z,6,1,'z','light_blue_stained_glass'); arch(65,5,z,6,1,'z','light_blue_stained_glass')
# iwan / gerbang utama
s.fill(27,4,39,43,26,42,W); s.walls(27,26,39,43,26,42,G)
for x in range(27,44,2): s.set(x,27,42,'quartz_block')
for z in range(39,43): arch(C,4,z,15,5,'x','air')
for x in (27,43): s.fill(x,4,43,x,31,43,'quartz_pillar'); s.set(x,32,43,G); s.set(x,33,43,'sea_lantern')
def onion(cx,cz,y,prof,n=G):
    for i,r in enumerate(prof): circ(s,cx,cz,y+i,r,n,3<i<len(prof)-3)
    t=y+len(prof); s.fill(cx,t,cz,cx,t+2,cz,G); s.set(cx,t+3,cz,'sea_lantern')
for y in range(22,28):
    circ(s,C,22,y,10,W)
    if 23<=y<=26:
        for dx,dz in ((10,0),(-10,0),(0,10),(0,-10),(7,7),(-7,7),(7,-7),(-7,-7)): s.set(C+dx,y,22+dz,'light_blue_stained_glass')
circ(s,C,22,28,11,G)
onion(C,22,29,(11,13,13,13,12,11,10,8,6,4,3,2,1))
def small(cx,cz,y):
    for k in range(3): circ(s,cx,cz,y+k,3,W)
    onion(cx,cz,y+3,(4,5,5,4,3,2,1))
for x in (20,50):
    for z in (12,34): small(x,z,22)
for x in (10,60): small(x,24,15)
for x in (4,66):
    for z in (3,43):
        for y in range(4,37):
            circ(s,x,z,y,2,'quartz_block' if y%8 else G,False)
        for y in (20,36): circ(s,x,z,y+1,3,W,False)
        for y in range(38,41): s.fill(x-1,y,z-1,x+1,y,z+1,'quartz_pillar')
        onion(x,z,41,(2,3,3,2,1))
# taman depan: kolam, air mancur, pohon, tembok + gapura
s.fill(32,0,50,38,0,80,'water',level=0); s.walls(31,1,49,39,1,81,W); s.fill(32,1,50,38,1,80,'air')
for x in (27,43): s.fill(x-1,0,49,x+1,0,86,'smooth_stone')
s.fill(34,0,64,36,2,66,W); s.fill(35,3,65,35,5,65,'quartz_pillar'); s.set(35,6,65,'sea_lantern')
for z in range(52,80,7):
    for x in (18,52,10,60):
        s.fill(x,1,z,x,4,z,'oak_log'); circ(s,x,z,4,2,'azalea_leaves',False); circ(s,x,z,5,2,'azalea_leaves',False); circ(s,x,z,6,1,'azalea_leaves',False)
    for x in (23,47): s.f(x,1,z,'pot_tanaman')
s.walls(0,1,49,70,3,87,W); s.fill(3,1,49,67,3,49,'air'); s.fill(30,1,87,40,3,87,'air')
for x in (29,41): s.fill(x-1,1,86,x,12,87,W); small_y=13; s.fill(x-1,13,86,x,13,87,G)
s.fill(31,10,86,39,12,87,W); s.fill(31,13,86,39,13,87,G)
# interior aula takhta (lantai y=3)
s.fill(16,3,8,54,3,38,'polished_diorite'); s.fill(C-2,4,14,C+2,4,42,'red_carpet')
for z in (17,23,29,35):
    for x in (24,46): s.fill(x,4,z,x,19,z,'quartz_pillar'); s.set(x,19,z,G); s.set(x,4,z,'chiseled_quartz_block'); s.set(x,10,z,'sea_lantern')
    for x in (30,40): s.set(x,20,z,'lampu_gantung',facing='south')
for i in range(3): s.fill(27+i*2,4+i,8,43-i*2,4+i,15-i,G if i==2 else W)
s.f(C,7,10,'takhta')
for x in (C-3,C+3): s.f(x,7,10,'lampu_berdiri'); s.f(x,7,12,'pot_tanaman')
for x in (29,31,39,41): s.set(x,15,8,'red_wall_banner',facing='south')
for x in (15,55): s.fill(x,4,22,x,8,26,'air')
s.fill(6,3,13,14,3,35,'spruce_planks'); s.fill(56,3,13,64,3,35,'dark_oak_planks')
for z in range(18,31): s.f(10,4,z,'meja'); s.f(9,4,z,'kursi','east'); s.f(11,4,z,'kursi','west')
for i,n in enumerate(['kulkas','wastafel','kompor','kompor','meja','lemari']): s.f(6,4,13+i,n,'east')
s.fill(57,4,24,63,4,24,W); s.fill(59,4,24,61,8,24,'air')
for z in range(26,35): s.fill(64,4,z,64,7,z,'bookshelf'); s.fill(56,4,z,56,6,z,'bookshelf') if not 22<=z<=26 else None
s.f(60,4,30,'meja'); s.f(60,4,31,'kursi','north'); s.fill(58,4,15,62,4,20,'purple_carpet')
for x in (59,61): s.bed(x,4,15,'red')
s.f(57,4,13,'lampu_berdiri'); s.f(63,4,13,'lampu_berdiri'); s.f(63,4,18,'lemari','west'); s.f(60,4,22,'sofa','north')
for x in (10,60): s.set(x,12,24,'lampu_gantung',facing='south')
s.save('istana')
