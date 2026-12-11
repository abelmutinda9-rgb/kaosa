import re, os, sys
REPL = [
 ("mobile_about_credit_newtube","mobile_about_credit_base2"),("mobile_about_credit_smarttube","mobile_about_credit_base1"),
 ("com.liskovsoft.smartyoutubetv2","com.kaosa.base"),("com/liskovsoft/smartyoutubetv2","com/kaosa/base"),("com_liskovsoft_smartyoutubetv2","com_kaosa_base"),
 ("com.liskovsoft","com.kaosa"),("com/liskovsoft","com/kaosa"),("com_liskovsoft","com_kaosa"),
 ("com.newtube","com.kaosa"),("com/newtube","com/kaosa"),("com_newtube","com_kaosa"),
 ("io.yash.meetube","com.abel.kaosa"),("io/yash/meetube","com/abel/kaosa"),
 ("github.com/yashoncode/meetube","github.com/abelmutinda9-rgb/kaosa"),
 ("SmartYouTubeTV","Kaosa"),("smartyoutubetv2","kaosa"),("smartyoutubetv","kaosa"),
 ("SmartTubeNext","Kaosa"),("smartTube","kaosaApp"),("SmartTube","Kaosa"),("Smarttube","Kaosa"),("smarttube","kaosa"),("SMARTTUBE","KAOSA"),("Smart Tube","Kaosa"),
 ("MeeTube","Kaosa"),("Meetube","Kaosa"),("meetube","kaosa"),("MEETUBE","KAOSA"),("MeeTUBE","KAOSA"),
 ("NewTube","Kaosa"),("Newtube","Kaosa"),("newtube","kaosacore"),("NEWTUBE","KAOSA"),
 ("LiskovSoft","Kaosa"),("Liskovsoft","Kaosa"),("liskovsoft","kaosa"),("LISKOVSOFT","KAOSA"),
 ("yashoncode","abelmutinda9-rgb"),("yuliskov","abelmutinda9-rgb"),
]
PAT = re.compile("|".join(re.escape(a) for a,_ in REPL))
MAP = dict(REPL)
def sub(s): return PAT.sub(lambda m: MAP[m.group(0)], s)

SKIP_CONTENT = re.compile(r'(^|/)(LICENSE(\.md|\.txt)?|NOTICE(\.md|\.txt)?|dep5)$')
def run(root):
    # move package dirs
    import shutil
    moves=[("com/liskovsoft/smartyoutubetv2","com/kaosa/base"),("com/liskovsoft","com/kaosa"),("com/newtube","com/kaosa"),("io/yash/meetube","com/abel/kaosa")]
    for src,dst in moves:
        for dp, dns, fns in list(os.walk(root)):
            if dp.endswith('/'+src) and os.path.isdir(dp):
                target = dp[:-len(src)] + dst
                os.makedirs(target, exist_ok=True)
                for item in os.listdir(dp):
                    s_, t_ = os.path.join(dp,item), os.path.join(target,item)
                    if os.path.exists(t_): raise SystemExit("collision "+t_)
                    shutil.move(s_, t_)
                os.rmdir(dp)
                parent=os.path.dirname(dp)
                while parent!=root and not os.listdir(parent):
                    os.rmdir(parent); parent=os.path.dirname(parent)
    # rename paths, deepest first
    for dp, dns, fns in os.walk(root, topdown=False):
        if '/.git/' in dp+'/' and '/.github' not in dp: continue
        for n in fns + dns:
            new = sub(n)
            if new != n:
                os.rename(os.path.join(dp,n), os.path.join(dp,new))
    changed=0
    for dp, dns, fns in os.walk(root):
        if '/.git/' in dp+'/' and '/.github' not in dp: continue
        for n in fns:
            p=os.path.join(dp,n)
            if SKIP_CONTENT.search(p): continue
            b=open(p,'rb').read()
            if b'\0' in b[:8000]: continue
            try: t=b.decode('utf-8')
            except UnicodeDecodeError:
                t=b.decode('latin-1'); enc='latin-1'
            else: enc='utf-8'
            nt=sub(t)
            if nt!=t:
                open(p,'wb').write(nt.encode(enc)); changed+=1
    print("files changed", changed)
if __name__=='__main__': run(sys.argv[1])
