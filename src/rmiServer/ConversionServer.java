package rmiServer;

	import java.rmi.Naming;
	import java.rmi.registry.LocateRegistry;
	import rmiService.ConversionImpl;

	public class ConversionServer{
		public static void main (String[]args) {
		try {
			// Démarrer le registre RMI 
			LocateRegistry.createRegistry(1099);
			
			 // Création de l'objet distant 
			ConversionImpl Convert = new ConversionImpl();
			
			// 3) publier l'objet dans le registre avec un nom logique
	        String name = "ConversionService";
	        Naming.rebind(name, Convert);
			 
		}catch ( Exception e) 
		{e.printStackTrace();}

	}
	}

