package InterfaceAula5_02;

public class CadeiraAzul implements Movel{
	
	@Override
	public void sentar() {
    	System.out.println ("A cadeira está sendo ocupada");
    }
	@Override
	public void armazenar() {
    	System.out.println ("A cadeira está armazenando livros");
    }
	@Override
	public void movimentar() {
    	System.out.println ("A cadeira está sendo movimentada");
    }
	@Override
	public void levantar() {
    	System.out.println ("A cadeira está sendo levantadad");
    }
}
