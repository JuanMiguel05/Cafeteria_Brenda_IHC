package com.cafeteria.cafeteriafx;

import java.util.ArrayList;
import java.util.List;

public class Catalogo {

    private static final String CAFE = "/imagenes/Cafes/";
    private static final String TE   = "/imagenes/Te/";
    private static final String POST = "/imagenes/Postres/";
    private static final String DES  = "/imagenes/Desayunos/";

    public static List<Producto> getCafes() {
        List<Producto> lista = new ArrayList<>();
        lista.add(new Producto("Capuchino Artesanal", 65,  "Cafe", CAFE + "CapuchinoArtesanal.png"));
        lista.add(new Producto("Americano",           40,  "Cafe", CAFE + "CapuchinoAmericano.png"));
        lista.add(new Producto("Latte Vainilla",      60,  "Cafe", CAFE + "LatteVainilla.png"));
        lista.add(new Producto("Mocha Helado",        70,  "Cafe", CAFE + "MochaHelado.png"));
        lista.add(new Producto("Expresso Doble",      45,  "Cafe", CAFE + "ExpressoDoble.png"));
        lista.add(new Producto("Flat White",          55,  "Cafe", CAFE + "FlatWhite.png"));
        lista.add(new Producto("Caramel Macchiato",   75,  "Cafe", CAFE + "CaramelMacchiato.png"));
        lista.add(new Producto("Cafe de Olla",        35,  "Cafe", CAFE + "CafeDeOlla.png"));
        lista.add(new Producto("Affogato",            65,  "Cafe", CAFE + "Affogato.png"));
        lista.add(new Producto("Cold Brew",           50,  "Cafe", CAFE + "ColdBrew.png"));
        lista.add(new Producto("Frappe Oreo",         80,  "Cafe", CAFE + "FrappeOreo.png"));
        lista.add(new Producto("Frappe Cajeta",       80,  "Cafe", CAFE + "FrappeCajeta.png"));
        lista.add(new Producto("Cafe Islandes",       90,  "Cafe", CAFE + "CafeIrlandes.png"));
        lista.add(new Producto("Cortado",             45,  "Cafe", CAFE + "CafeCortado.png"));
        lista.add(new Producto("Bombon",              50,  "Cafe", CAFE + "CafeBombon.png"));
        lista.add(new Producto("Vienes",              60,  "Cafe", CAFE + "CafeVienes.png"));
        return lista;
    }

    public static List<Producto> getTes() {
        List<Producto> lista = new ArrayList<>();
        lista.add(new Producto("Te Verde",        35, "Tes", TE + "TeVerde.png"));
        lista.add(new Producto("Te Negro",        35, "Tes", TE + "TeNegro.png"));
        lista.add(new Producto("Chai Latte",      55, "Tes", TE + "ChaiLatte.png"));
        lista.add(new Producto("Manzanilla",      30, "Tes", TE + "TeManzanilla.png"));
        lista.add(new Producto("Te de Limon",     30, "Tes", TE + "TeLimon.png"));
        lista.add(new Producto("Infusion Frutal", 45, "Tes", TE + "TeFrutal.png"));
        lista.add(new Producto("Te Blanco",       40, "Tes", TE + "TeBlanco.png"));
        lista.add(new Producto("Matcha Latte",    65, "Tes", TE + "MatchaLatte.png"));
        lista.add(new Producto("Te Rojo",         35, "Tes", TE + "TeeRojo.png"));
        lista.add(new Producto("Inf. Jengibre",   40, "Tes", TE + "InfusionJengibre.png"));
        lista.add(new Producto("Te de Menta",     30, "Tes", TE + "TeDeMenta.png"));
        lista.add(new Producto("Inf. Relajante",  45, "Tes", TE + "InfusionRelajante.png"));
        lista.add(new Producto("Earl Grey",       50, "Tes", TE + "EarlGrey.png"));
        lista.add(new Producto("Te de Canela",    35, "Tes", TE + "TeDeCanela.png"));
        lista.add(new Producto("Infusion Detox",  55, "Tes", TE + "InfusionDetox.png"));
        lista.add(new Producto("Te Helado",       40, "Tes", TE + "TeHelado.png"));
        return lista;
    }

    public static List<Producto> getPostres() {
        List<Producto> lista = new ArrayList<>();
        lista.add(new Producto("Cheesecake",        70, "Postres", POST + "cheesecake.png"));
        lista.add(new Producto("Pastel Chocolate",  65, "Postres", POST + "PastelDeChocolate.png"));
        lista.add(new Producto("Muffin Arandano",   40, "Postres", POST + "muffinArandano.png"));
        lista.add(new Producto("Galleta Avena",     25, "Postres", POST + "GalletaAvena.png"));
        lista.add(new Producto("Brownie Nuez",      45, "Postres", POST + "brownie.png"));
        lista.add(new Producto("Tarta Manzana",     55, "Postres", POST + "TartaManzana.png"));
        lista.add(new Producto("Donas Decoradas",   30, "Postres", POST + "DonasDecoradas.png"));
        lista.add(new Producto("Crepa Dulce",       60, "Postres", POST + "CrepaDulce.png"));
        lista.add(new Producto("Gelatina Frutas",   25, "Postres", POST + "GelatinaFruta.png"));
        lista.add(new Producto("Flan Napolitano",   40, "Postres", POST + "FlanNapolitano.png"));
        lista.add(new Producto("Pay de Limon",      45, "Postres", POST + "PayDeLimon.png"));
        lista.add(new Producto("Alfajores",         35, "Postres", POST + "Alfajores.png"));
        lista.add(new Producto("Concha con Nata",   35, "Postres", POST + "ConchaConNata.png"));
        lista.add(new Producto("Cuernito Dulce",    30, "Postres", POST + "CuernitoDulce.png"));
        lista.add(new Producto("Pastel Red Velvet", 70, "Postres", POST + "RedVelvet.png"));
        lista.add(new Producto("Helado Vaso",       45, "Postres", POST + "VasoHelado.png"));
        return lista;
    }

    public static List<Producto> getDesayunos() {
        List<Producto> lista = new ArrayList<>();
        lista.add(new Producto("Chilaquiles",       95,  "Desayunos", DES + "chilaquiles.png"));
        lista.add(new Producto("Omelette",          85,  "Desayunos", DES + "omelet.png"));
        lista.add(new Producto("Molletes",          60,  "Desayunos", DES + "Molletes.png"));
        lista.add(new Producto("Enchiladas",        105, "Desayunos", DES + "Enchiladas.png"));
        lista.add(new Producto("Sandwich Integral", 75,  "Desayunos", DES + "Sandwich.png"));
        lista.add(new Producto("Fruta con Yogurt",  50,  "Desayunos", DES + "FrutaConYogur.png"));
        lista.add(new Producto("Hot Cakes",         70,  "Desayunos", DES + "Hotcakes.png"));
        lista.add(new Producto("Huevos al Gusto",   80,  "Desayunos", DES + "Huevos.png"));
        lista.add(new Producto("Bagel Jamon",       65,  "Desayunos", DES + "BagelJamon.png"));
        lista.add(new Producto("Waffles Mixtos",    85,  "Desayunos", DES + "Waffles.png"));
        lista.add(new Producto("Burritos Pollo",    75,  "Desayunos", DES + "Burritos.png"));
        lista.add(new Producto("Avena con Leche",   45,  "Desayunos", DES + "Avena.png"));
        lista.add(new Producto("Pozole",            70,  "Desayunos", DES + "Pozole.png"));
        lista.add(new Producto("Tamales Gourmet",   40,  "Desayunos", DES + "TamalesGourmet.png"));
        lista.add(new Producto("Sopes Sencillos",   60,  "Desayunos", DES + "SopesSencillos.png"));
        lista.add(new Producto("Club Sandwich",     110, "Desayunos", DES + "ClubSandwich.png"));
        return lista;
    }

    public static List<String[]> getCombos() {
        List<String[]> lista = new ArrayList<>();
        lista.add(new String[]{"Combo Tradicional",    "150", "Chilaquiles",      "Te Verde",        "Muffin Arandano"});
        lista.add(new String[]{"Combo Energetico",     "165", "Omelette",         "Chai Latte",      "Brownie Nuez"});
        lista.add(new String[]{"Combo Ligero",         "130", "Fruta con Yogurt", "Te de Limon",     "Galleta Avena"});
        lista.add(new String[]{"Combo Dulce Amanecer", "145", "Hot Cakes",        "Te Negro",        "Donas Decoradas"});
        lista.add(new String[]{"Combo Mexicano",       "125", "Molletes",         "Infusion Frutal", "Gelatina Frutas"});
        lista.add(new String[]{"Combo Especial",       "180", "Sandwich Integral","Matcha Latte",    "Cheesecake"});
        return lista;
    }
}