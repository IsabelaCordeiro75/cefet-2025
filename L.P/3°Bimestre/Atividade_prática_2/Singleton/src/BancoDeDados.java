public class BancoDeDados {
    private static BancoDeDados instancia ;
    private BancoDeDados () {}

    public static BancoDeDados getInstancia () {
        if ( instancia == null ) {
            instancia = new BancoDeDados () ;
        }
        return instancia ;
    }
}