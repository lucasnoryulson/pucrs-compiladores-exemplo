import java.util.ArrayList;

public class TS_entry
{
   private String id;
   private ClasseID classe;
   private TS_entry tipo;
   private String escopo;

   private int nroElementos;
   private TS_entry tipoBase;

   private TabSimb locals;

   public TS_entry(String umId, TS_entry umTipo, ClasseID umaClasse) {
      this(umId, umTipo, umaClasse, 0, null);
   }

   public TS_entry(String umId, TS_entry umTipo, ClasseID umaClasse, int elems, TS_entry tp) {
      id = umId;
      tipo = umTipo;
      classe = umaClasse;
      nroElementos = elems;
      tipoBase = tp;
      escopo = "";
      locals = null;
   }

   public String getId()         { return id; }
   public TS_entry getTipo()     { return tipo; }
   public TS_entry getTipoBase() { return tipoBase; }
   public ClasseID getClasse()   { return classe; }
   public String getEscopo()     { return escopo; }

   public void setEscopo(String e) { escopo = e; }

   public TabSimb getLocals() {
       if (locals == null) locals = new TabSimb();
       return locals;
   }

   public String toString() {
       StringBuilder aux = new StringBuilder("");

       aux.append(String.format("%-16s", id));
       aux.append(String.format("%-16s", classe));
       aux.append(String.format("%-16s", escopo));
       aux.append(tipo2str(this.tipo));

       if (classe == ClasseID.NomeStruct && locals != null) {
           for (TS_entry campo : locals.getLista()) {
               aux.append("\n        ");
               aux.append(campo.toString());
           }
       }

       return aux.toString();
   }

   public String getTipoStr() {
       return tipo2str(this);
   }

   public String tipo2str(TS_entry tipo) {
      if (tipo == null)                              return "null";
      else if (tipo == Parser.Tp_INT)                return "int";
      else if (tipo == Parser.Tp_BOOL)               return "boolean";
      else if (tipo == Parser.Tp_DOUBLE)             return "double";
      else if (tipo == Parser.Tp_STRING)             return "string";
      else if (tipo == Parser.Tp_ERRO)               return "_erro_";
      else if (tipo == Parser.Tp_STRUCT)             return "struct";
      else if (tipo.getClasse() == ClasseID.NomeStruct) return tipo.getId();
      else if (tipo.getTipo() != null)               return String.format("array(%d,%s)",
                                                         tipo.nroElementos,
                                                         tipo2str(tipo.tipoBase));
      else                                           return "???";
   }
}
