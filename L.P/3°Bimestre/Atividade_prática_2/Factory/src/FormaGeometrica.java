abstract class FormaGeometrica {
    public abstract void FormulaArea () ;
}

class Circulo extends FormaGeometrica {
    public void FormulaArea () {
        System .out . println (" A fórmula para a área é: pi*r^2");
    }
}

class Quadrado extends FormaGeometrica {
    public void FormulaArea () {
        System . out . println (" A fórmula para a área é: a^2");
    }
}

class Logistica {
    public static FormaGeometrica criarFormaGeometrica ( String tipo ) {
        if ( tipo . equals (" Circulo ")) return new Circulo () ;
        else return new Quadrado () ;
    }
}
