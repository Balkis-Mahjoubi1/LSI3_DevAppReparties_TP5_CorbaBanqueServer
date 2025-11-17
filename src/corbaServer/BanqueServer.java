package corbaServer;


import org.omg.CORBA.ORB;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.CosNaming.NameComponent;

import corbaBanque.IBanqueRemote;
import corbaBanque.IBanqueRemoteHelper;
import corbaBanque.IBanqueRemotePOA;


public class BanqueServer {
public static void main(String[] args) {
try {
// 1) Initialiser l'ORB
ORB orb = ORB.init(args, null);


// 2) Obtenir root POA et activer POAManager
POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
rootpoa.the_POAManager().activate();


// 3) Créer le servant et obtenir sa référence CORBA
BanqueImpl servant = new BanqueImpl();
org.omg.CORBA.Object ref = rootpoa.servant_to_reference(servant);
IBanqueRemote href = IBanqueRemoteHelper.narrow(ref);


// 4) Obtenir le NameService
org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);


// 5) Enregistrer sous le nom "IBanque"
String name = "IBanque";
NameComponent[] path = ncRef.to_name(name);
ncRef.rebind(path, href);


System.out.println("[Serveur] Banque prête et enregistrée sous le nom '" + name + "'");


// 6) Attente des requêtes clients
}