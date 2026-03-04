import java.util.ArrayList;

public class ControladorEstudiantes {

    private ArrayList<Estudiante> lista = new ArrayList<>();

    public void agregar(Estudiante e) {
        lista.add(e);
    }

    public Estudiante buscar(String documento) {
        for (Estudiante e : lista) {
            if (e.getDocumento().equals(documento)) {
                return e;
            }
        }
        return null;
    }

    public boolean eliminar(String documento) {
        Estudiante e = buscar(documento);
        if (e != null) {
            lista.remove(e);
            return true;
        }
        return false;
    }

    public ArrayList<Estudiante> getLista() {
        return lista;
    }
}
