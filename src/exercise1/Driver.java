package exercise1;

public class Driver {
    public static void main(String[] args) {
        Singers singer1 = new Singers();

        System.out.println("Default Values");
        System.out.println("ID: "+ singer1.getId());
        System.out.println("Name: "+ singer1.getName());
        System.out.println("Address: "+singer1.getAddress());
        System.out.println("Date of Birth: "+ singer1.getDate_of_birth());
        System.out.println("Albums Published: "+ singer1.getAlbums());
        System.out.println("");

        singer1.setAll(1,"Sabrina Carpenter","Hollywood Hills","May 11 1999",7);

        System.out.println("Set All Values Setter");
        System.out.println("ID: "+ singer1.getId());
        System.out.println("Name: "+ singer1.getName());
        System.out.println("Address "+ singer1.getAddress());
        System.out.println("Date of Birth: "+ singer1.getDate_of_birth());
        System.out.println("Albums Published: "+ singer1.getAlbums());
        System.out.println("");

        singer1.setId(2);
        singer1.setName("Taylor Swift");
        singer1.setAddress("New York City");
        singer1.setDate_of_birth("December 13 1989");
        singer1.setAlbums(15);

        System.out.println("Set All Values Individually");
        System.out.println("ID: "+ singer1.getId());
        System.out.println("Name: "+ singer1.getName());
        System.out.println("Address "+ singer1.getAddress());
        System.out.println("Date of Birth: "+ singer1.getDate_of_birth());
        System.out.println("Albums Published: "+ singer1.getAlbums());
    }
}

