package Grafos;

public class GrafoMatriz {

    private int numVerts;
    private static final int MaxVerts = 20;
    private Vertice[] verts;
    private int[][] matAd;

    // CONSTRUCTOR
    public GrafoMatriz() {
        this(MaxVerts);
    }

    public GrafoMatriz(int mx) {
        matAd = new int[mx][mx];
        verts = new Vertice[mx];
        for (int i = 0; i < mx; i++) {
            for (int j = 0; j < mx; j++) {
                matAd[i][j] = 0;
            }
        }
        numVerts = 0;
    }

    // AÑADIR VERTICE
    public void nuevoVertice(String nom) {
        boolean esta = numVertice(nom) >= 0;
        if (!esta) {
            Vertice v = new Vertice(nom);
            v.asigVert(numVerts);
            verts[numVerts++] = v;
        }
    }

    private int numVertice(String vs) {
        Vertice v = new Vertice(vs);
        for (int i = 0; i < numVerts; i++) {
            if (verts[i].equals(v)) {
                return i;
            }
        }
        return -1;
    }

    // AÑADIR ARCO SIN PESO (valor 1 por defecto)
    public void nuevoArco(String a, String b) throws Exception {
        nuevoArco(a, b, 1);
    }

    public void nuevoArco(int va, int vb) throws Exception {
        nuevoArco(va, vb, 1);
    }

    // AÑADIR ARCO CON PESO
    public void nuevoArco(String a, String b, int peso) throws Exception {
        int va  = numVertice(a);
        int vb = numVertice(b);
        if (va  < 0 || vb < 0) {
            throw new Exception("Vértice no existe");
        }
        matAd[va][vb] = peso;
    }

    public void nuevoArco(int va, int vb, int peso) throws Exception {
        if (va  < 0 || vb < 0 || va  >= numVerts || vb >= numVerts) {
            throw new Exception("Vértice no existe");
        }
        matAd[va][vb] = peso;
    }

    // VERIFICAR ADYACENCIA
    public boolean adyacente(String a, String b) throws Exception {
        int va  = numVertice(a);
        int vb = numVertice(b);
        if (va  < 0 || vb < 0) {
            throw new Exception("Vértice no existe");
        }
        return matAd[va][vb] != 0;
    }

    public boolean adyacente(int va, int vb) throws Exception {
        if (va  < 0 || vb < 0 || va  >= numVerts || vb >= numVerts) {
            throw new Exception("Vértice no existe");
        }
        return matAd[va][vb] != 0;
    }

    // GRADO DE ENTRADA
    public int gradoEntrada(String nombre) throws Exception {
        int v = numVertice(nombre);
        if (v < 0) {
            throw new Exception("Vértice no existe");
        }

        int grado = 0;
        for (int i = 0; i < numVerts; i++) {
            if (matAd[i][v] != 0) {
                grado++;
            }
        }
        return grado;
    }

    // GRADO DE SALIDA
    public int gradoSalida(String nombre) throws Exception {
        int v = numVertice(nombre);
        if (v < 0) {
            throw new Exception("Vértice no existe");
        }

        int grado = 0;
        for (int j = 0; j < numVerts; j++) {
            if (matAd[v][j] != 0) {
                grado++;
            }
        }
        return grado;
    }

    // GETTERS
    public Vertice getVertice(int i) {
        if (i < 0 || i >= numVerts) {
            return null;
        }
        return verts[i];
    }

    public int[][] getMatrizAdyacencia() {
        return matAd;
    }

    public int getNumVerts() {
        return numVerts;
    }
}
