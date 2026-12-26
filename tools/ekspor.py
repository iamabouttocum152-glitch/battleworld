# Ekspor ke mod: tekstur HD 32px, model furnitur, blok bangunan, template .nbt (dijalankan oleh futur.py)
import random,shutil
from PIL import Image,ImageDraw
def tex(name,kind,c):
    rnd=random.Random(name); im=Image.new('RGB',(32,32)); px=im.load()
    k=lambda f:tuple(max(0,min(255,int(v*f))) for v in c)
    for x in range(32):
        for y in range(32): px[x,y]=k(1+rnd.uniform(-.025,.025))
    g=ImageDraw.Draw(im)
    if kind=='marmer':
        for _ in range(4):
            x,y=rnd.randrange(32),0
            while y<32: g.point((x%32,y),fill=k(.9)); g.point(((x+1)%32,y),fill=k(.95)); y+=1; x+=rnd.choice((-1,0,1,1))
        g.rectangle([0,0,31,31],outline=k(.88)); g.line([1,1,30,1],fill=k(1.07))
    elif kind=='ubin':
        for x in (0,16):
            for y in (0,16): g.rectangle([x,y,x+15,y+15],outline=k(.82)); g.polygon([(x+8,y+3),(x+13,y+8),(x+8,y+13),(x+3,y+8)],outline=k(.92))
    elif kind=='pilar':
        for x in range(32): g.line([x,0,x,31],fill=k((1.08,1.02,.92,.8)[x%8//2]))
        for y in (0,1,30,31): g.line([0,y,31,y],fill=k(.85))
    elif kind=='emas':
        g.rectangle([0,0,31,31],outline=k(.6)); g.rectangle([2,2,29,29],outline=k(1.3)); g.rectangle([5,5,26,26],outline=k(.75))
        g.polygon([(16,7),(25,16),(16,25),(7,16)],fill=k(1.15),outline=k(.65)); g.ellipse([13,13,18,18],fill=k(1.4),outline=k(.7))
    elif kind=='sisik':
        for r in range(5):
            for i in range(-1,5):
                x=i*8+(4 if r%2 else 0); y=r*8-4
                g.pieslice([x,y,x+7,y+11],0,180,fill=k(.9+.05*(r%2)),outline=k(.65)); g.arc([x+1,y+1,x+6,y+9],20,160,fill=k(1.3))
    elif kind=='kayu':
        for y in range(32):
            f=.9+.2*rnd.random()
            for x in range(32): px[x,y]=k(f+rnd.uniform(-.05,.05))
        for y in (0,10,21): g.line([0,y,31,y],fill=k(.6))
    elif kind=='kain':
        for x in range(32):
            for y in range(32): px[x,y]=k(1.06 if (x+y)%4<2 else .94)
        g.rectangle([1,1,30,30],outline=k(.7))
        for i in range(3,30,4): g.point([(i,3),(i,28),(3,i),(28,i)],fill=k(1.4))
    elif kind=='logam':
        for y in range(32): g.line([0,y,31,y],fill=k(1+rnd.uniform(-.09,.09)))
        g.rectangle([0,0,31,31],outline=k(.7))
        for p in ((3,3),(28,3),(3,28),(28,28)): g.ellipse([p[0]-1,p[1]-1,p[0]+1,p[1]+1],fill=k(1.35))
    elif kind=='daun':
        for _ in range(110):
            x,y=rnd.randrange(32),rnd.randrange(32); g.ellipse([x,y,x+3,y+2],fill=k(rnd.uniform(.6,1.35)))
    else:  # kilap
        for i in range(-32,32,11): g.line([i,31,i+31,0],fill=k(1.18))
        g.rectangle([0,0,31,31],outline=k(.75))
    os.makedirs(A+'textures/block',exist_ok=True); im.save(A+f'textures/block/{name}.png')
TEX={'quartz_block_side':('marmer',(238,235,228)),'quartz_block_top':('marmer',(240,238,232)),'gold_block':('emas',(228,180,52)),'emerald_block':('emas',(40,190,110)),
 'iron_block':('logam',(200,205,212)),'black_concrete':('kilap',(26,27,34)),'smooth_stone':('marmer',(175,178,184)),'light_blue_concrete':('kilap',(90,180,235)),
 'white_wool':('kain',(232,234,238)),'red_wool':('kain',(160,32,44)),'cyan_wool':('kain',(24,130,150)),'orange_concrete':('kilap',(245,130,30)),
 'dark_oak_planks':('kayu',(78,50,30)),'oak_planks':('kayu',(160,120,70)),'stripped_oak_log':('kayu',(180,140,86)),'oak_log':('kayu',(105,80,48)),
 'terracotta':('logam',(160,92,66)),'azalea_leaves':('daun',(80,150,60)),'glowstone':('kilap',(250,215,130)),'sea_lantern':('kilap',(190,250,235))}
BLOK={'marmer':('Marmer Kerajaan','marmer',(236,236,232),0),'lantai_marmer':('Lantai Marmer','ubin',(214,216,222),0),'pilar_marmer':('Pilar Marmer','pilar',(232,226,212),0),
 'emas_ukir':('Emas Ukir','emas',(228,180,52),0),'atap_safir':('Atap Safir','sisik',(40,88,190),0),'atap_langit':('Atap Langit','sisik',(92,178,232),0)}
lang=json.load(open(A+'lang/en_us.json'))
def item(n,label,model):
    dump(A+f'items/{n}.json',{"model":{"type":"minecraft:model","model":f"battleworld:block/{n}"}})
    dump(D+f'loot_table/blocks/{n}.json',{"type":"minecraft:block","pools":[{"rolls":1,"entries":[{"type":"minecraft:item","name":"battleworld:"+n}]}]})
    dump(A+f'models/block/{n}.json',model); lang['block.battleworld.'+n]=label
for n,(label,kind,c,_) in BLOK.items():
    tex(n,kind,c); item(n,label,{"parent":"minecraft:block/cube_all","textures":{"all":"battleworld:block/"+n}})
    dump(A+f'blockstates/{n}.json',{"variants":{"":{"model":"battleworld:block/"+n}}})
for n,(label,used,els) in F.items():
    t={k:'battleworld:block/hd_'+v for k,v in used.items()}; t['particle']=t['a']
    for v in used.values(): tex('hd_'+v,*TEX[v])
    out=[]
    for e in els:
        (x,y,z),(X,Y,Z)=e['from'],e['to']; faces={}
        for f,v in e['faces'].items():
            w,h=(X-x,Z-z) if f in('up','down') else (X-x,Y-y) if f in('north','south') else (Z-z,Y-y)
            faces[f]={"texture":v['texture'],"uv":[0,0,min(16,w),min(16,h)]}
        out.append({"from":e['from'],"to":e['to'],"faces":faces})
    item(n,label,{"parent":"minecraft:block/block","textures":t,"elements":out})
    dump(A+f'blockstates/{n}.json',{"variants":{f"facing={d}":{"model":f"battleworld:block/{n}","y":r} for d,r in (('north',0),('east',90),('south',180),('west',270))}})
json.dump(lang,open(A+'lang/en_us.json','w'),indent=1)

# rapikan furnitur: tidak tembus, menumpuk, atau menempel pilar
def bersih(b):
    short=lambda v:v[0].split(':')[1]; hapus=0
    for p in sorted(b,key=lambda q:(q[1],q[0],q[2])):
        if p not in b or short(b[p]) not in F: continue
        n=short(b[p]); els=F[n][2]; x,y,z=p
        buang=any(q in b and short(b[q])=='quartz_pillar' for q in ((x+1,y,z),(x-1,y,z),(x,y,z+1),(x,y,z-1)))
        cek=[]
        if max(e['to'][1] for e in els)>16 and n!='lampu_gantung': cek.append((x,y+1,z))
        if min(e['from'][0] for e in els)<0 or max(e['to'][0] for e in els)>16:
            side=dict(b[p][1]).get('facing','north') in('north','south')
            cek+=[(x+d,y,z) if side else (x,y,z+d) for d in(-1,1)]
        for q in cek:
            if q in b:
                if short(b[q]) in F or short(b[q]).endswith('carpet'): del b[q]
                else: buang=True
        if buang: del b[p]; hapus+=1
    return hapus
GANTI={'smooth_quartz':'marmer','quartz_block':'marmer','white_concrete':'marmer','polished_diorite':'lantai_marmer','quartz_pillar':'pilar_marmer','gold_block':'emas_ukir','blue_concrete':'atap_safir','light_blue_concrete':'atap_langit'}
shutil.rmtree(D+'structure/takhta',ignore_errors=True)
for name,(b,E) in list(OUT.items()):
    print(name,'furnitur dirapikan:',bersih(b))
    s=S(); s.b={}
    for p,(n,pr) in b.items():
        k=n.split(':')[1]; s.b[p]=('battleworld:'+GANTI[k] if k in GANTI else n,pr)
    s.save(name)
