package service;
@Override
public void retirer(float mt, long code) {
Compte c = comptes.get(code);
if (c == null) {
System.out.println("[Serveur] retirer: compte introuvable (" + code + ")");
return;
}
if (c.solde < mt) {
System.out.println("[Serveur] retirer: solde insuffisant pour compte " + code + " (solde=" + c.solde + ")");
return;
}
c.solde = c.solde - mt;
System.out.println("[Serveur] retiré " + mt + " du compte " + code + " -> solde=" + c.solde);
}


@Override
public Compte getCompte(long code) {
Compte c = comptes.get(code);
if (c == null) {
System.out.println("[Serveur] getCompte: compte introuvable (" + code + ")");
Compte empty = new Compte();
empty.code = 0;
empty.solde = 0f;
return empty;
}
// Retourner une nouvelle instance (sécurité)
Compte ret = new Compte();
ret.code = c.code;
ret.solde = c.solde;
System.out.println("[Serveur] getCompte: renvoie compte " + ret.code + " solde=" + ret.solde);
return ret;
}


@Override
public tabComptes getComptes() {
tabComptes seq = new tabComptes();
synchronized (comptes) {
for (Compte c : comptes.values()) {
Compte copy = new Compte();
copy.code = c.code;
copy.solde = c.solde;
seq.add(copy);
}
}
System.out.println("[Serveur] getComptes: renvoyé " + seq.size() + " comptes");
return seq;
}


@Override
public double conversion(float mt) {
double taux = 3.3; // taux fixe pour le TP
double res = mt * taux;
System.out.println("[Serveur] conversion: " + mt + " EUR -> " + res + " DT");
return res;
}
