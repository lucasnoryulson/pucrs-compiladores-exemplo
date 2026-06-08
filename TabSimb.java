import java.util.ArrayList;
import java.util.Iterator;


public class TabSimb
{
    private ArrayList<TS_entry> lista;

    public TabSimb( )
    {
        lista = new ArrayList<TS_entry>();
    }

    public void insert( TS_entry nodo ) {
      lista.add(nodo);
    }

    public void listar() {
      System.out.println("\n\nListagem da tabela de simbolos:\n");
      System.out.printf("%-16s%-16s%-16s%s\n", "ident", "Classe", "Escopo", "Tipo");
      System.out.println();
      for (TS_entry nodo : lista) {
          System.out.println(nodo);
      }
    }

    public TS_entry pesquisa(String umId) {
      for (TS_entry nodo : lista) {
          if (nodo.getId().equals(umId)) {
	      return nodo;
            }
      }
      return null;
    }

    public ArrayList<TS_entry> getLista() { return lista; }
}
