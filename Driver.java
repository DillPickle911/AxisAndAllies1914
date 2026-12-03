import java.util.Scanner;
import java.util.ArrayList;

public class Driver
{
   public static final int INFANTRY = 0;
   public static final int ARTILLERY = 1;
   public static final int TANK = 2;
   public static final int FIGHTER = 3;
   public static final int BATTLESHIP = 4;
   public static final int CRUISER = 5;
   public static final int SUBMARINE = 6;
   public static final int TRANSPORT = 7;
   
   public static int phase = -1;
   public static boolean countryClicked = false;

   public static final int[] PRICES = {3, 4, 6, 6, 12, 9, 6, 6};

   public static final int ALLIED = 0;
   public static final int CENTRAL = 1;

   public static final String[] TURN_START_TEXT = new String[]{"It is Austria-Hungary's turn.", "It is the Russian Empire's turn.", "It is Germany's turn.", "It is France's turn.", "It is the British Empire's turn.", "It is the Ottoman Empire's turn.", "It is Italy's turn.", "It is the United States' turn."};
   
   public static Country GERMANY = new Country("German Empire", 35, "Berlin", true, true);
   public static Country AUSTRIA_HUNGARY = new Country("Austria-Hungary", 26, "Vienna", true, true);
   public static Country OTTOMAN_EMPIRE = new Country("Ottoman Empire", 16, "Constantinople", true, true);
   public static Country UK = new Country("United Kingdom", 30, "London", true, false);
   public static Country FRANCE = new Country("France", 24, "Paris", true, false);
   public static Country RUSSIA = new Country("Russian Empire", 25, "Moscow", true, false);
   public static Country ITALY = new Country("Kingdom of Italy", 14, "Rome", true, false);
   public static Country USA = new Country("United States of America", 20, "Washington", true, false);
   public static Country NEUTRAL = new Country("None", 0, "None", false, false);
   
   public static Country[] TURN_ORDER = new Country[]{AUSTRIA_HUNGARY, RUSSIA, GERMANY, FRANCE, UK, OTTOMAN_EMPIRE, ITALY, USA};
      
        // AUSTRIA_HUNGARY
   public static Territory VIE = new Territory("Vienna", AUSTRIA_HUNGARY, true, 6, new String[]{"Bohemia", "Tyrolia", "Trieste", "Budapest", "Galicia"});
   public static Territory BOH = new Territory("Bohemia", AUSTRIA_HUNGARY, false, 3, new String[]{"Vienna", "Tyrolia", "Galicia", "Silesia", "Hanover", "Munich"});
   public static Territory TYR = new Territory("Tyrolia", AUSTRIA_HUNGARY, false, 4, new String[]{"Vienna", "Trieste", "Bohemia", "Munich", "Switzerland", "Venice"});
   public static Territory TRI = new Territory("Trieste", AUSTRIA_HUNGARY, false, 4, new String[]{"Vienna", "Tyrolia", "Budapest", "Venice", "Albania", "Serbia", "Sea Zone 18"});
   public static Territory BUD = new Territory("Budapest", AUSTRIA_HUNGARY, false, 6, new String[]{"Vienna", "Trieste", "Galicia", "Romania", "Serbia"});
   public static Territory GAL = new Territory("Galicia", AUSTRIA_HUNGARY, false, 3, new String[]{"Vienna", "Bohemia", "Budapest", "Poland", "Ukraine", "Romania", "Silesia"});
   
      
        // RUSSIA
   public static Territory FIN = new Territory("Finland", RUSSIA, false, 2, new String[]{"Karelia", "Norway", "Sweden", "Sea Zone 6", "Sea Zone 12"});
   public static Territory KAR = new Territory("Karelia", RUSSIA, false, 2, new String[]{"Finland", "Moscow", "Livonia", "Sea Zone 6", "Sea Zone 12"});
   public static Territory LIV = new Territory("Livonia", RUSSIA, false, 2, new String[]{"Karelia", "Moscow", "Belarus", "Poland", "Sea Zone 12"});
   public static Territory POL = new Territory("Poland", RUSSIA, false, 3, new String[]{"Livonia", "Belarus", "Ukraine", "Galicia", "Prussia", "Silesia", "Sea Zone 12"});
   public static Territory BEL = new Territory("Belarus", RUSSIA, false, 2, new String[]{"Livonia", "Moscow", "Poland", "Ukraine"});
   public static Territory MOS = new Territory("Moscow", RUSSIA, true, 6, new String[]{"Karelia", "Livonia", "Belarus", "Ukraine", "Tatarstan"});
   public static Territory UKR = new Territory("Ukraine", RUSSIA, false, 3, new String[]{"Poland", "Belarus", "Moscow", "Tatarstan", "Sevastopol", "Romania", "Galicia"});
   public static Territory TAT = new Territory("Tatarstan", RUSSIA, false, 1, new String[]{"Moscow", "Ukraine", "Sevastopol", "Kazakhstan", "Sea Zone 30"});
   public static Territory SEV = new Territory("Sevastopol", RUSSIA, false, 3, new String[]{"Tatarstan", "Ukraine", "Romania", "Mesopotamia", "Persia", "Sea Zone 21", "Sea Zone 30"});
   public static Territory KAZ = new Territory("Kazakhstan", RUSSIA, false, 1, new String[]{"Tatarstan", "Persia", "Afghanistan", "Sea Zone 30"});
   
        // GERMANY
   public static Territory BER = new Territory("Berlin", GERMANY, true, 8, new String[]{"Kiel", "Prussia", "Silesia", "Hanover", "Sea Zone 11"});
   public static Territory KIE = new Territory("Kiel", GERMANY, false, 2, new String[]{"Denmark", "Berlin", "Hanover", "Ruhr", "Holland", "Sea Zone 10"});
   public static Territory RUH = new Territory("Ruhr", GERMANY, false, 6, new String[]{"Holland", "Kiel", "Hanover", "Munich", "Alsace", "Belgium"});
   public static Territory ALS = new Territory("Alsace", GERMANY, false, 3, new String[]{"Ruhr", "Munich", "Switzerland", "Lorraine", "Belgium"});
   public static Territory MUN = new Territory("Munich", GERMANY, false, 4, new String[]{"Alsace", "Ruhr", "Hanover", "Bohemia", "Tyrolia", "Switzerland"});
   public static Territory HAN = new Territory("Hanover", GERMANY, false, 2, new String[]{"Munich", "Ruhr", "Kiel", "Berlin", "Silesia", "Bohemia"});
   public static Territory SIL = new Territory("Silesia", GERMANY, false, 3, new String[]{"Hanover", "Berlin", "Prussia", "Poland", "Galicia", "Bohemia"});
   public static Territory PRU = new Territory("Prussia", GERMANY, false, 3, new String[]{"Silesia", "Berlin", "Poland", "Sea Zone 11"});
   public static Territory TOG = new Territory("Togoalnd", GERMANY, false, 1, new String[]{"Gold Coast", "Nigeria", "Sea Zone 23"});
   public static Territory KAM = new Territory("Kamerun", GERMANY, false, 1, new String[]{"Nigeria", "French Equatorial Africa", "Belgian Congo", "Sea Zone 24"});
   public static Territory GEA = new Territory("German East Africa", GERMANY, false, 1, new String[]{"Belgian Congo", "British East Africa", "Portugese East Africa", "Rhodesia", "Sea Zone 26"});
   public static Territory SWA = new Territory("South West Africa", GERMANY, false, 1, new String[]{"Angola", "Union of South Africa", "Sea Zone 24"});
   
        // FRANCE
   public static Territory PAR = new Territory("Paris", FRANCE, true, 6, new String[]{"Brest", "Picardy", "Burgundy", "Bordeaux"});
   public static Territory PIC = new Territory("Picardy", FRANCE, false, 2, new String[]{"Brest", "Paris", "Burgundy", "Lorraine", "Belgium", "Sea Zone 8", "Sea Zone 9"});
   public static Territory BRE = new Territory("Brest", FRANCE, false, 2, new String[]{"Brest", "Picardy","Bordeaux", "Sea Zone 8", "Sea Zone 15"});
   public static Territory BOR = new Territory("Bordeaux", FRANCE, false, 2, new String[]{"Brest", "Paris", "Burgundy", "Marseilles", "Spain", "Sea Zone 15"});
   public static Territory BUR = new Territory("Burgundy", FRANCE, false, 2, new String[]{"Picardy", "Paris", "Bordeaux", "Marseilles", "Lorraine", "Switzerland", "Piedmont"});
   public static Territory LOR = new Territory("Lorraine", FRANCE, false, 2, new String[]{"Burgundy", "Picardy", "Belgium", "Alsace", "Switzerland"});
   public static Territory COR = new Territory("Corsica", FRANCE, false, 0, new String[]{"Sea Zone 16"});
   public static Territory MAR = new Territory("Marseilles", FRANCE, false, 2, new String[]{"Spain", "Bordeaux", "Burgundy", "Piedmont", "Sea Zone 16"});
   public static Territory MOR = new Territory("Morocco", FRANCE, false, 1, new String[]{"Spain", "Bordeaux", "Burgundy", "Piedmont", "Sea Zone 14"});
   public static Territory ALG = new Territory("Algeria", FRANCE, false, 1, new String[]{"Spain", "Bordeaux", "Burgundy", "Piedmont", "Sea Zone 16"});
   public static Territory TUN = new Territory("Tunisia", FRANCE, false, 1, new String[]{"Spain", "Bordeaux", "Burgundy", "Piedmont", "Sea Zone 16"});
   public static Territory FWA = new Territory("French West Africa", FRANCE, false, 1, new String[]{"Spain", "Bordeaux", "Burgundy", "Piedmont", "Sea Zone 22", "Sea Zone 23"});
   public static Territory MAD = new Territory("Madagascar", FRANCE, false, 1, new String[]{"Sea Zone 26"});
   
        // BRITAIN
   public static Territory LON = new Territory("London", UK, true, 6, new String[]{"Wales", "Yorkshire", "Sea Zone 9"});
   public static Territory WAL = new Territory("Wales", UK, false, 3, new String[]{"London", "Yorkshire", "Sea Zone 8"});
   public static Territory YOR = new Territory("Yorkshire", UK, false, 2, new String[]{"Wales", "London", "Scotland", "Sea Zone 8", "Sea Zone 9"});
   public static Territory SCO = new Territory("Scotland", UK, false, 2, new String[]{"Yorkshire", "Sea Zone 4", "Sea Zone 8", "Sea Zone 9"});
   public static Territory IRE = new Territory("Ireland", UK, false, 1, new String[]{"Sea Zone 3", "Sea Zone 7", "Sea Zone 8"});
   public static Territory CAN = new Territory("Canada", UK, false, 4, new String[]{"United States of America", "Sea Zone 2"});
   public static Territory IND = new Territory("India", UK, true, 4, new String[]{"Afghanistan", "Persia", "Sea Zone 29"});
   public static Territory EGY = new Territory("Egypt", UK, false, 2, new String[]{"Anglo-Egyptian Sudan", "Libya", "Trans-Jordan", "Sea Zone 19", "Sea Zone 28"});
   public static Territory AES = new Territory("Anglo Egyptian Sudan", UK, false, 1, new String[]{"Egypt", "Empire of Ethiopia", "British East Africa", "Belgian Congo", "French Equatorial Africa", "Sea Zone 28"});
   public static Territory BEA = new Territory("British East Africa", UK, false, 1, new String[]{"Anglo-Egyptian Sudan", "Empire of Ethiopia", "Somaliland", "German East Africa", "Belgian Congo", "Sea Zone 26"});
   public static Territory RHO = new Territory("Rhodesia", UK, false, 1, new String[]{"Union of South Africa", "Angola", "Belgian Congo", "German East Africa", "Portugese East Africa"});
   public static Territory UNI = new Territory("Union of South Africa", UK, false, 1, new String[]{"South West Africa", "Angola", "Rhodesia", "Portugese East Africa", "Sea Zone 25"});
   public static Territory GC = new Territory("Gold Coast", UK, false, 1, new String[]{"French West Africa", "Togoland", "Sea Zone 23"});
   public static Territory NIG = new Territory("Nigeria", UK, false, 1, new String[]{"Togoland", "Kamerun", "Sea Zone 24"});
      
        // OTTOMAN EMPIRE
   public static Territory CON = new Territory("Constantinople", OTTOMAN_EMPIRE, true, 6, new String[]{"Bulgaria", "Greece", "Ankara", "Smyrna", "Sea Zone 20", "Sea Zone 20A"});
   public static Territory SMY = new Territory("Smyrna", OTTOMAN_EMPIRE, false, 2, new String[]{"Constantinople", "Ankara", "Syrian Desert", "Trans-Jordan", "Sea Zone 19"});
   public static Territory ANK = new Territory("Ankara", OTTOMAN_EMPIRE, false, 3, new String[]{"Constantinople", "Smyrna", "Syrian Desert", "Mesopotamia", "Sea Zone 20"});
   public static Territory MES = new Territory("Mesopotamia", OTTOMAN_EMPIRE, false, 3, new String[]{"Ankara", "Syrian Desert", "Arabia", "Sevastopol", "Persia", "Sea Zone 20"});
   public static Territory SYR = new Territory("Syrian Desert", OTTOMAN_EMPIRE, false, 1, new String[]{"Trans-Jordan", "Constantinople", "Ankara", "Mesopotamia", "Arabia"});
   public static Territory TRA = new Territory("Trans-Jordan", OTTOMAN_EMPIRE, false, 1, new String[]{"Egypt", "Smyrna", "Syrian Desert", "Arabia", "Sea Zone 19", "Sea Zone 28"});
      
        // ITALY
   public static Territory PIE = new Territory("Piedmont", ITALY, false, 6, new String[]{"Marseilles", "Burgundy", "Switzerland", "Venice", "Tuscany", "Sea Zone 17"});
   public static Territory VEN = new Territory("Venice", ITALY, false, 3, new String[]{"Tuscany", "Piedmont", "Switzerland", "Tyrolia", "Trieste", "Sea Zone 18"});
   public static Territory TUS = new Territory("Tuscany", ITALY, false, 3, new String[]{"Piedmont", "Venice", "Rome", "Sea Zone 17", "Sea Zone 18"});
   public static Territory ROM = new Territory("Rome", ITALY, true, 3, new String[]{"Tuscany", "Naples", "Sea Zone 17"});
   public static Territory NAP = new Territory("Naples", ITALY, false, 3, new String[]{"Rome", "Sea Zone 17"});
   public static Territory LIB = new Territory("Libya", ITALY, false, 3, new String[]{"Tunisia", "Egypt", "Sea Zone 17"});
   public static Territory SOM = new Territory("Somaliland", ITALY, false, 3, new String[]{"British East Africa", "Empire of Ethiopia", "Sea Zone 27"});
   public static Territory SAR = new Territory("Sardinia", ITALY, false, 0, new String[]{"Sea Zone 17"});
   public static Territory SIC = new Territory("Sicily", ITALY, false, 0, new String[]{"Sea Zone 17"});
      
        // USA
   public static Territory WAS = new Territory("Washington", USA, true, 20, new String[]{"Canada", "Sea Zone 1"});
      
        // NEUTRALS
   public static Territory NOR = new NeutralTerritory(NEUTRAL, false, "Norway", 4, new String[]{"Sweden", "Finland", "Sea Zone 5", "Sea Zone 10"});
   public static Territory SWE = new NeutralTerritory(NEUTRAL, false, "Sweden", 4, new String[]{"Norway", "Finland", "Sea Zone 11", "Sea Zone 12"});
   public static Territory DEN = new NeutralTerritory(NEUTRAL, false, "Denmark", 2, new String[]{"Kiel", "Sea Zone 10", "Sea Zone 11"});
   public static Territory HOL = new NeutralTerritory(NEUTRAL, false, "Holland", 2, new String[]{"Belgium", "Ruhr", "Kiel", "Sea Zone 10"});
   public static Territory SWI = new NeutralTerritory(NEUTRAL, false, "Switzerland", 1, new String[]{"Alsace", "Munich", "Tyrolia", "Venice", "Piedmont", "Burgundy", "Lorraine"});
   public static Territory SPA = new NeutralTerritory(NEUTRAL, false, "Spain", 4, new String[]{"Portugal", "Bordeaux", "Marseilles", "Sea Zone 7", "Sea Zone 14", "Sea Zone 15", "Sea Zone 16"});
   public static Territory SPM = new NeutralTerritory(NEUTRAL, false, "Spanish Morocco", 1, new String[]{"Morocco", "Algeria", "Sea Zone 14", "Sea Zone 16"});
   public static Territory ETH = new NeutralTerritory(NEUTRAL, false, "Empire of Ethiopia", 1, new String[]{"Somaliland", "British East Africa", "Anglo-Egyptian Sudan", "Sea Zone 28"});
   public static Territory GRE = new NeutralTerritory(NEUTRAL, false, "Greece", 2, new String[]{"Albania", "Serbia", "Bulgaria", "Constantinople", "Sea Zone 17", "Sea Zone 20A"});
   public static Territory PER = new NeutralTerritory(NEUTRAL, false, "Persia", 2, new String[]{"Mesopotamia", "Sevastopol", "Kazakhstan", "Afghanistan", "India", "Sea Zone 29", "Sea Zone 30"});
   public static Territory AFG = new NeutralTerritory(NEUTRAL, false, "Afghanistan", 1, new String[]{"Persia", "Kazakhstan", "India"});
   public static Territory BLG = new NeutralTerritory(FRANCE, false, "Belgium", 2, new String[]{"Picardy", "Lorraine", "Alsace", "Ruhr", "Holland", "Sea Zone 9"});
   public static Territory POR = new NeutralTerritory(FRANCE, false, "Portugal", 2, new String[]{"Spain", "Sea Zone 14"});
   public static Territory ALB = new NeutralTerritory(ITALY, false, "Albania", 2, new String[]{"Trieste", "Serbia", "Greece", "Sea Zone 17"});
   public static Territory SER = new NeutralTerritory(RUSSIA, false, "Serbia", 2, new String[]{"Greece", "Albania", "Trieste", "Budapest", "Romania", "Bulgaria"});
   public static Territory RMN = new NeutralTerritory(RUSSIA, false, "Romania", 3, new String[]{"Bulgaria", "Serbia", "Budapest", "Galicia", "Ukraine", "Sevastopol", "Sea Zone 21"});
   public static Territory BUL = new NeutralTerritory(OTTOMAN_EMPIRE, false, "Bulgaria", 3, new String[]{"Constantinople", "Greece", "Serbia", "Romania", "Sea Zone 21"});
   public static Territory ARA = new NeutralTerritory(UK, false, "Arabia", 1, new String[]{"Picardy", "Lorraine", "Alsace", "Ruhr", "Holland", "Sea Zone 27", "Sea Zone 28", "Sea Zone 29"});
   public static Territory BAL = new NeutralTerritory(NEUTRAL, false, "Balearic Islands", 0, new String[]{"Sea Zone 16"});
   public static Territory ANG = new NeutralTerritory(NEUTRAL, true, "Angola", 1, new String[]{"Sea Zone 24", "South West Africa", "Union of South Africa", "Rhodesia", "Belgian Congo"});
   public static Territory BEC = new NeutralTerritory(NEUTRAL, true, "Belgian Congo", 1, new String[]{"Sea Zone 24", "Kamerun", "German East Africa", "Rhodesia", "Angola", "French Equitorial Africa", "Anglo Eygptian Sudan"});
   public static Territory PEA = new NeutralTerritory(NEUTRAL, true, "Belgian Congo", 1, new String[]{"Sea Zone 26", "Union of South Africa", "German East Africa", "Rhodesia"});
      
      // SEA ZONES
   public static SeaZone SZ1 = new SeaZone(1, new String[]{"Washington", "Sea Zone 2", "Sea Zone 13"});
   public static SeaZone SZ2 = new SeaZone(2, new String[]{"Canada", "Sea Zone 1", "Sea Zone 3", "Sea Zone 7", "Sea Zone 13", "Sea Zone 14"});
   public static SeaZone SZ3 = new SeaZone(3, new String[]{"Ireland", "Sea Zone 2", "Sea Zone 4", "Sea Zone 7", "Sea Zone 8"});
   public static SeaZone SZ4 = new SeaZone(4, new String[]{"Scotland", "Sea Zone 3", "Sea Zone 5", "Sea Zone 8", "Sea Zone 9"});
   public static SeaZone SZ5 = new SeaZone(5, new String[]{"Norway", "Sea Zone 4", "Sea Zone 6", "Sea Zone 9", "Sea Zone 10"});
   public static SeaZone SZ6 = new SeaZone(6, new String[]{"Karelia", "Sea Zone 5"});
   public static SeaZone SZ7 = new SeaZone(7, new String[]{"Ireland", "Spain", "Sea Zone 2", "Sea Zone 3", "Sea Zone 8", "Sea Zone 14", "Sea Zone 15"});
   public static SeaZone SZ8 = new SeaZone(8, new String[]{"Ireland", "Wales", "Yorkshire", "Scotland", "Brest", "Picardy", "Sea Zone 3", "Sea Zone 4", "Sea Zone 7", "Sea Zone 9", "Sea Zone 15"});
   public static SeaZone SZ9 = new SeaZone(9, new String[]{"Scotland", "Yorkshire", "London", "Picardy", "Belgium", "Sea Zone 4", "Sea Zone 5", "Sea Zone 8", "Sea Zone 10"});
   public static SeaZone SZ10 = new SeaZone(10, new String[]{"Holland", "Kiel", "Denmark", "Norway", "Sea Zone 5", "Sea Zone 9", "Sea Zone 11"});
   public static SeaZone SZ11 = new SeaZone(11, new String[]{"Sweden", "Denmark", "Berlin", "Prussia", "Sea Zone 10", "Sea Zone 12"});
   public static SeaZone SZ12 = new SeaZone(12, new String[]{"Sweden", "Finland", "Karelia", "Livonia", "Poland", "Sea Zone 11"});
   public static SeaZone SZ13 = new SeaZone(13, new String[]{"Sea Zone 1", "Sea Zone 2", "Sea Zone 7", "Sea Zone 14", "Sea Zone 22"});
   public static SeaZone SZ14 = new SeaZone(14, new String[]{"Morocco", "Spanish Morocco", "Portugal", "Spain", "Sea Zone 2", "Sea Zone 7", "Sea Zone 13", "Sea Zone "});
   public static SeaZone SZ15 = new SeaZone(15, new String[]{"Spain", "Brest", "Bordeaux", "Sea Zone 7", "Sea Zone 8"});
   public static SeaZone SZ16 = new SeaZone(16, new String[]{"Spain", "Spanish Morocco", "Algeria", "Tunisia", "Marseilles", "Sea Zone 14"});
   public static SeaZone SZ17 = new SeaZone(17, new String[]{"Libya", "Egypt", "Piedmont", "Tuscany", "Rome", "Naples", "Albania", "Greece", "Sea Zone 18", "Sea Zone 16", "Sea Zone 20A", "Sea Zone 19"});
   public static SeaZone SZ18 = new SeaZone(18, new String[]{"Tuscany", "Venice", "Trieste", "Sea Zone 17"});
   public static SeaZone SZ19 = new SeaZone(19, new String[]{"Egypt", "Trans-Jordan", "Smyrna", "Sea Zone 28"});
   public static SeaZone SZ20 = new SeaZone(20, new String[]{"Constantinople", "Ankarra", "Mesopotamia", "Sea Zone 20A", "Sea Zone 21"});
   public static SeaZone SZ20A = new SeaZone("Sea Zone 20A", new String[]{"Greece", "Constantinople", "Sea Zone 20"});
   public static SeaZone SZ21 = new SeaZone(21, new String[]{"Sevastopol", "Bulgaria", "Romania", "Sea Zone 20"});
   public static SeaZone SZ22 = new SeaZone(22, new String[]{"French West Africa", "Sea Zone 13", "Sea Zone 14", "Sea Zone 23"});
   public static SeaZone SZ23 = new SeaZone(23, new String[]{"French West Africa", "Gold Coast", "Togoland", "Sea Zone 22", "Sea Zone 24"});
   public static SeaZone SZ24 = new SeaZone(24, new String[]{"Nigeria", "Kamerun", "Belgian Congo", "Angola", "South West Africa", "Sea Zone 23", "Sea Zone 25"});
   public static SeaZone SZ25 = new SeaZone(25, new String[]{"Union of South Africa", "Sea Zone 24", "Sea Zone 26"});
   public static SeaZone SZ26 = new SeaZone(26, new String[]{"Madagascar", "Portugese East Africa", "German East Africa", "British East Africa", "Sea Zone 25", "Sea Zone 27"});
   public static SeaZone SZ27 = new SeaZone(27, new String[]{"Somaliland", "Arabia", "Sea Zone 29", "Sea Zone 26", "Sea Zone 28"});
   public static SeaZone SZ28 = new SeaZone(28, new String[]{"Trans-Jordan", "Arabia", "Empire of Ethiopia", "Anglo-Egyptian Sudan", "Egypt", "Sea Zone 27", "Sea Zone 19"});
   public static SeaZone SZ29 = new SeaZone(29, new String[]{"Arabia", "Mesopotamia", "Persia", "India", "Sea Zone 27"});
   public static SeaZone SZ30 = new SeaZone(30, new String[]{"Sevastopol", "Persia", "Kazakhstan", "Tatarstan"});
      
   public static Territory PRDL = new Territory("Production Zone", NEUTRAL, false, 0, new String[]{});
   public static SeaZone PRDS = new SeaZone("Production Zone", new String[]{});
   
   public static Territory[] board = new Territory[]{VIE, BOH, TYR, TRI, BUD, GAL, 
                                                        FIN, KAR, LIV, POL, BEL, MOS, UKR, TAT, SEV, KAZ, 
                                                        BER, KIE, RUH, ALS, MUN, HAN, SIL, PRU, TOG, KAM, GEA, SWA, 
                                                        PAR, PIC, BRE, BOR, BUR, LOR, MOR, ALG, TUN, FWA, MAR, MAD, COR,
                                                        LON, WAL, YOR, IRE, SCO, CAN, IND, AES, BEA, RHO, UNI, GC, NIG, 
                                                        CON, SMY, ANK, MES, SYR, TRA, 
                                                        PIE, VEN, TUS, ROM, NAP, LIB, SOM, 
                                                        WAS, 
                                                        NOR, SWE, DEN, HOL, SWI, SPA, SPM, ETH, GRE, PER, AFG, BLG, POR, ALB, SER, RMN, BUL, ARA,
                                                        SZ1, SZ2, SZ3, SZ4, SZ5, SZ6, SZ7, SZ8, SZ9, SZ10, SZ11, SZ12, SZ13, SZ14, SZ15, 
                                                        SZ16, SZ17, SZ18, SZ19, SZ20, SZ20A, SZ21, SZ22, SZ23, SZ24, SZ25, SZ26, SZ27, SZ28, SZ29, SZ30};
   
   public static void main(String[] args)
   {    
      // ADD STARTING TROOPS
         // AUSTRIA-HUNGARY
      VIE.addTroops(AUSTRIA_HUNGARY, INFANTRY, 12);
      VIE.addTroops(AUSTRIA_HUNGARY, ARTILLERY, 2);
      
      BOH.addTroops(AUSTRIA_HUNGARY, INFANTRY, 6);
      BOH.addTroops(AUSTRIA_HUNGARY, ARTILLERY, 2);
      
      TYR.addTroops(AUSTRIA_HUNGARY, INFANTRY, 6);
      TYR.addTroops(AUSTRIA_HUNGARY, ARTILLERY, 2);
      
      TRI.addTroops(AUSTRIA_HUNGARY, INFANTRY, 6);
      TRI.addTroops(AUSTRIA_HUNGARY, ARTILLERY, 2);
      
      BUD.addTroops(AUSTRIA_HUNGARY, INFANTRY, 12);
      BUD.addTroops(AUSTRIA_HUNGARY, ARTILLERY, 2);
      
      GAL.addTroops(AUSTRIA_HUNGARY, INFANTRY, 6);
      GAL.addTroops(AUSTRIA_HUNGARY, ARTILLERY, 2);
   
      
        // RUSSIA
      FIN.addTroops(RUSSIA, INFANTRY, 1);
      
      KAR.addTroops(RUSSIA, INFANTRY, 1);
      
      LIV.addTroops(RUSSIA, INFANTRY, 3);
      LIV.addTroops(RUSSIA, ARTILLERY, 2);
      
      POL.addTroops(RUSSIA, INFANTRY, 6);
      POL.addTroops(RUSSIA, ARTILLERY, 2);
      
      BEL.addTroops(RUSSIA, INFANTRY, 6);
      BEL.addTroops(RUSSIA, ARTILLERY, 2);
      
      MOS.addTroops(RUSSIA, INFANTRY, 6);
      MOS.addTroops(RUSSIA, ARTILLERY, 2);
      
      UKR.addTroops(RUSSIA, INFANTRY, 6);
      UKR.addTroops(RUSSIA, ARTILLERY, 2);
      
      TAT.addTroops(RUSSIA, INFANTRY, 3);
      TAT.addTroops(RUSSIA, ARTILLERY, 1);
      
      SEV.addTroops(RUSSIA, INFANTRY, 3);
      SEV.addTroops(RUSSIA, ARTILLERY, 2);
      
      KAZ.addTroops(RUSSIA, INFANTRY, 1);
   
   
        // GERMANY
      BER.addTroops(GERMANY, INFANTRY, 13);
      BER.addTroops(GERMANY, ARTILLERY, 3);
      BER.addTroops(GERMANY, FIGHTER, 1);
      
      KIE.addTroops(GERMANY, INFANTRY, 3);
      KIE.addTroops(GERMANY, ARTILLERY, 4);
      
      RUH.addTroops(GERMANY, INFANTRY, 7);
      RUH.addTroops(GERMANY, ARTILLERY, 3);
      
      ALS.addTroops(GERMANY, INFANTRY, 7);
      ALS.addTroops(GERMANY, ARTILLERY, 3);
      
      MUN.addTroops(GERMANY, INFANTRY, 11);
      MUN.addTroops(GERMANY, ARTILLERY, 3);
      
      HAN.addTroops(GERMANY, INFANTRY, 6);
      
      SIL.addTroops(GERMANY, INFANTRY, 6);
      SIL.addTroops(GERMANY, ARTILLERY, 3);
      
      PRU.addTroops(GERMANY, INFANTRY, 6);
      PRU.addTroops(GERMANY, ARTILLERY, 3);
      
      TOG.addTroops(GERMANY, INFANTRY, 1);
      
      KAM.addTroops(GERMANY, INFANTRY, 1);
      
      GEA.addTroops(GERMANY, INFANTRY, 1);
      
      SWA.addTroops(GERMANY, INFANTRY, 1);
      SWA.addTroops(GERMANY, ARTILLERY, 1);
   
   
        // FRANCE
      PAR.addTroops(FRANCE, INFANTRY, 6);
      PAR.addTroops(FRANCE, ARTILLERY, 2);
      PAR.addTroops(FRANCE, FIGHTER, 1);
   
      PIC.addTroops(FRANCE, INFANTRY, 6);
      PIC.addTroops(FRANCE, ARTILLERY, 2);
   
      BRE.addTroops(FRANCE, INFANTRY, 1);
   
      BOR.addTroops(FRANCE, INFANTRY, 1);
   
      BUR.addTroops(FRANCE, INFANTRY, 6);
      BUR.addTroops(FRANCE, ARTILLERY, 2);
   
      LOR.addTroops(FRANCE, INFANTRY, 6);
      LOR.addTroops(FRANCE, ARTILLERY, 2);
   
      MOR.addTroops(FRANCE, INFANTRY, 1);
   
      ALG.addTroops(FRANCE, INFANTRY, 1);
   
      TUN.addTroops(FRANCE, INFANTRY, 1);
   
      FWA.addTroops(FRANCE, INFANTRY, 1);   
   
        // BRITAIN
      LON.addTroops(UK, INFANTRY, 6);
      LON.addTroops(UK, ARTILLERY, 2);
      
      WAL.addTroops(UK, INFANTRY, 4);
      WAL.addTroops(UK, ARTILLERY, 1);
      
      YOR.addTroops(UK, INFANTRY, 1);
      
      SCO.addTroops(UK, INFANTRY, 1);
            
      CAN.addTroops(UK, INFANTRY, 6);
      CAN.addTroops(UK, ARTILLERY, 2);
      
      IND.addTroops(UK, INFANTRY, 6);
      IND.addTroops(UK, ARTILLERY, 2);
      
      EGY.addTroops(UK, INFANTRY, 6);
      EGY.addTroops(UK, ARTILLERY, 2);
      
      AES.addTroops(UK, INFANTRY, 1);
      
      BEA.addTroops(UK, INFANTRY, 1);
      
      RHO.addTroops(UK, INFANTRY, 1);
      
      UNI.addTroops(UK, INFANTRY, 1);
      UNI.addTroops(UK, ARTILLERY, 1);      
      
        // OTTOMAN EMPIRE
      CON.addTroops(OTTOMAN_EMPIRE, INFANTRY, 6);
      CON.addTroops(OTTOMAN_EMPIRE, ARTILLERY, 2);
      
      SMY.addTroops(OTTOMAN_EMPIRE, INFANTRY, 6);
      SMY.addTroops(OTTOMAN_EMPIRE, ARTILLERY, 1);
      
      ANK.addTroops(OTTOMAN_EMPIRE, INFANTRY, 6);
      ANK.addTroops(OTTOMAN_EMPIRE, ARTILLERY, 1);
      
      MES.addTroops(OTTOMAN_EMPIRE, INFANTRY, 2);
      MES.addTroops(OTTOMAN_EMPIRE, ARTILLERY, 1);
      
      SYR.addTroops(OTTOMAN_EMPIRE, INFANTRY, 1);
      
      TRA.addTroops(OTTOMAN_EMPIRE, INFANTRY, 2);
      TRA.addTroops(OTTOMAN_EMPIRE, ARTILLERY, 1);
      
      
        // ITALY
      PIE.addTroops(ITALY, INFANTRY, 6);
      PIE.addTroops(ITALY, ARTILLERY, 2);
      
      VEN.addTroops(ITALY, INFANTRY, 6);
      VEN.addTroops(ITALY, ARTILLERY, 2);
      
      TUS.addTroops(ITALY, INFANTRY, 1);
      
      ROM.addTroops(ITALY, INFANTRY, 6);
      ROM.addTroops(ITALY, ARTILLERY, 2);
      
      NAP.addTroops(ITALY, INFANTRY, 1);
      
      LIB.addTroops(ITALY, INFANTRY, 1);
      LIB.addTroops(ITALY, ARTILLERY, 1);
      
      SOM.addTroops(ITALY, INFANTRY, 1);
      
      
        // USA
      WAS.addTroops(USA, INFANTRY, 6);
      WAS.addTroops(USA, ARTILLERY, 2);
   
   
      Scanner input = new Scanner(System.in);
        
      int alliedCapsTaken = 0;
      int centralCapsTaken = 0;
      int winner = -1;
      
      Picture pix = new Picture("images/board.png"); // this explores the board image
      pix.explore();
   
      Country curr = AUSTRIA_HUNGARY;
      
      while(winner == -1) // while there is no winner
      {
         for(int i = 0; i < TURN_ORDER.length; i++) // for each player's turn
         {
            curr = TURN_ORDER[i]; // set current player to the next player in the list
            System.out.println(TURN_START_TEXT[i]); // text for turn start i.e. "It is Austria-Hungary's turn."
            
            // phase 1: purchase and repair units
            phase = 1;
            // repair battleships
            
            // purchase units
            int unit = -2;
            Army producedUnits = new Army(curr, PRDL);
            Fleet producedShips = new Fleet(curr, PRDS);
            while(curr.getCredits() > 0) // building units
            {    
               System.out.println("You have " + curr.getCredits() + " IPCs left. What would you like to build? [-1 - stop, 0 - infantry (3 IPCs), 1 - artillery (4 IPCs), 2 - tank (6 IPCs), 3 - fighter (6 IPCs), 4 - battleship (12 IPCs), 5 - cruiser (9 IPCs), 6 - submarine (6 IPCs), 7 - transport (6 IPCs)]");
               unit = input.nextInt();
               if(unit < -1 || unit > 7)
                  continue;
               if(unit == -1)
                  break;
               if(unit < 4) // ground unit
                  producedUnits.addTroops(unit, 1);
               else
                  producedShips.addTroops(unit, 1);
               curr.changeCredits(-1 * PRICES[unit]); // subtracts the price
            }
            input.nextLine();
            
            // phase 2: movement
            phase = 2;
            String end = "";
            Territory loc = new Territory();
            ArrayList<String> moves = new ArrayList();
            ArrayList<Territory> newlyContested = new ArrayList();
            while(true)
            {
               garbageCollection(board); // removes empty armies
               
               System.out.println("Type the name of the location that you want to move to, or type 'stop' to stop.");
               end = input.nextLine().toLowerCase();
               if(end.equals("stop"))
                  break;
               else
               {
                  for(int j = 0; j < board.length; j++)
                  {
                     if(board[j].getName().toLowerCase().equals(end))
                     {
                        loc = board[j];
                        break;
                     }
                  }
                  String[] nei = loc.getNeighbors();
                  ArrayList<String> temp = new ArrayList();
                  for(int j = 0; j < nei.length; j++)
                  {
                        // turn string into territory
                     Territory c = getTerritory(nei[j]);
                     String[] secondNeighbors = c.getNeighbors(); // for planes
                     for(int k = 0; k < secondNeighbors.length; k++)
                     {
                        Territory z = getTerritory(secondNeighbors[k]);
                         ArrayList<Army> armies = new ArrayList<Army>();
                        if(curr.isCentralPower())
                           armies = c.getCentralPowers();
                        else
                           armies = c.getAlliedPowers();    
                        for(int y = 0; y < armies.size(); y++)
                        {
                           if(armies.get(y).getController().equals(curr) && armies.get(y).getFighters() != 0)
                           {
                             temp.add(secondNeighbors[k] + ":\n" + armies.get(y).getFighters());
                           }
                        }
                     }
                        // figure out which army list we're looking through
                     ArrayList<Army> armies = new ArrayList<Army>();
                     if(curr.isCentralPower())
                        armies = c.getCentralPowers();
                     else
                        armies = c.getAlliedPowers();
                        
                     for(int k = 0; k < armies.size(); k++)
                     {
                        if(armies.get(k).getController().equals(curr))
                        {
                           temp.add(nei[j] + ":\n" + armies.get(k));
                        }
                     }
                  }

                  boolean moving = true;
                  if(temp.size() > 0)
                  {
                     System.out.println("Here are the troops you can move into " + loc.getName() + ":");
                     for(int x = 0; x < temp.size(); x++)
                        System.out.println(temp.get(x));
                  }
                  else
                  {
                     System.out.println("None of your troops can reach " + loc.getName() + ".");
                     moving = false;
                  }
                  
                  while(moving)
                  {
                     String start = "";
                     Territory ploc = new Territory();
                     while(true)
                     {
                        start = "";
                        System.out.println("Where would you like to move troops into " + loc.getName() + " from? ('stop' to stop)");
                        start = input.nextLine();
                        if(start.equals("stop"))
                           break;
                     // turn string into territory
                        ploc = new Territory();
                        for(int k = 0; k < board.length; k++)
                        {
                           if(board[k].getName().toLowerCase().equals(start.toLowerCase()))
                           {
                              ploc = board[k];
                              break;
                           }
                        }
                        if(!ploc.getName().equals("none"))
                           break;
                     }
                     if(start.equals("stop"))
                        break;
                  // find out which army object we're looking at
                     ArrayList<Army> armies = new ArrayList<Army>();
                     Army theArmy = null;
                     if(curr.isCentralPower())
                        armies = ploc.getCentralPowers();
                     else
                        armies = ploc.getAlliedPowers();
                        
                     for(int k = 0; k < armies.size(); k++)
                     {
                        if(armies.get(k).getController().equals(curr))
                        {
                           theArmy = armies.get(k);
                        }
                     }
                  
                  // figure out how many of each unit are moving
                     int infantry = -1;
                     int artillery = -1;
                     int tanks = -1;
                     int fighters = -1;
                     
                     String ans = "some really stupid thing that not even the craziest person would ever type in this program to satisfy this particular prerequisite"; // a hidden gem
                     boolean furtherInput = true;
                     while(!ans.equals("y") && !ans.equals("n"))
                     {
                        System.out.println("Would you like to move all of your troops in " + ploc.getName() + " to " + loc.getName() + "? (y/n)");
                        ans = input.nextLine().toLowerCase();
                     }
                     if(ans.equals("y"))
                     {
                        furtherInput = false;
                        infantry = theArmy.getInfantry();
                        artillery = theArmy.getArtillery();
                        tanks = theArmy.getTanks();
                        fighters = theArmy.getFighters();
                     }
                     if(furtherInput)
                     {
                        if(theArmy.getInfantry() > 0)
                        {
                           while(infantry < 0 || infantry > theArmy.getInfantry())
                           {
                              System.out.println("How many infantry would you like to move? (up to " + theArmy.getInfantry() + ")");
                              infantry = input.nextInt();
                           }
                           if(infantry == theArmy.getInfantry())
                           {
                              artillery = theArmy.getArtillery();
                              tanks = theArmy.getTanks();
                              fighters = theArmy.getFighters();
                              System.out.println("Since you have chosen to move all of your infantry in " + ploc.getName() + ", the rest of your troops there will be moved automatically.");
                           }
                        }
                        if(theArmy.getArtillery() > 0)
                        {
                           while(artillery < 0 || artillery > theArmy.getArtillery())
                           {
                              System.out.println("How many artillery would you like to move? (up to " + theArmy.getArtillery() + ")");
                              artillery = input.nextInt();
                           }
                        }
                        if(theArmy.getTanks() > 0)
                        {
                           while(tanks < 0 || tanks > theArmy.getTanks())
                           {
                              System.out.println("How many tanks would you like to move? (up to " + theArmy.getTanks() + ")");
                              tanks = input.nextInt();
                           }
                        }
                        if(theArmy.getFighters() > 0)
                        {
                           while(fighters < 0 || fighters > theArmy.getFighters())
                           {
                              System.out.println("How many fighters would you like to move? (up to " + theArmy.getFighters() + ")");
                              fighters = input.nextInt();
                           }
                        }
                        input.nextLine();
                        if(infantry < 0)
                           infantry = 0;
                        if(artillery < 0)
                           artillery = 0;
                        if(tanks < 0)
                           tanks = 0;
                        if(fighters < 0)
                           fighters = 0;
                     }
                     
                     // store move data in moves arrayList
                     moves.add(ploc.getName() + ", " + loc.getName() + ", " + infantry + ", " + artillery + ", " + tanks + ", " + fighters);
                     // remove troops from starting location
                     ploc.addTroops(curr, INFANTRY, -1 * infantry);
                     ploc.addTroops(curr, ARTILLERY, -1 * artillery);
                     ploc.addTroops(curr, TANK, -1 * tanks);
                     ploc.addTroops(curr, FIGHTER, -1 * fighters);
                  }
               }
            }
            
            // for each move the player made this turn, complete the move
            for(int a = 0; a < moves.size(); a++)
            {
               String[] temp = moves.get(a).split(", "); //ploc, loc, inf, art, tank, fig
               // turn string into territory
               Territory ploc = new Territory();
               for(int k = 0; k < board.length; k++)
               {
                  if(board[k].getName().toLowerCase().equals(temp[0].toLowerCase()))
                  {
                     ploc = board[k];
                     break;
                  }
               }
               loc = new Territory();
               for(int k = 0; k < board.length; k++)
               {
                  if(board[k].getName().toLowerCase().equals(temp[1].toLowerCase()))
                  {
                     loc = board[k];
                     break;
                  }
               }
               // add troops to end location
               loc.addTroops(curr, INFANTRY, Integer.parseInt(temp[2]));
               loc.addTroops(curr, ARTILLERY, Integer.parseInt(temp[3]));
               loc.addTroops(curr, TANK, Integer.parseInt(temp[4]));
               loc.addTroops(curr, FIGHTER, Integer.parseInt(temp[5]));
               // set the territory to be contested if needed
               if(loc.getAlliedPowers().size() > 0 && loc.getCentralPowers().size() > 0 && !loc.isContested())
               {
                  loc.setContested(true);
                  System.out.println(loc.getName() + " is now contested.");
                  newlyContested.add(loc);
               }
                        
               // mobilize a neutral territory if needed
               if(loc.getController().getName().equals("none"))
               {
                  NeutralTerritory temp2 = (NeutralTerritory)(loc);
                  ArrayList<Army> armies2 = new ArrayList<Army>();
                  if(!curr.isCentralPower())
                     armies2 = temp2.getAlliedPowers();
                  else
                     armies2 = temp2.getCentralPowers();
                  // friendly mobilize
                  if(temp2.getAlignment().equals(curr) && !temp2.getMobilizationStatus())
                  {
                     temp2.setController(curr);
                     temp2.friendlyMobilize(armies2.get(0));
                  }
                  // enemy mobilize
                  else if(!temp2.getMobilizationStatus())
                  {
                     temp2.setContested(true);
                     System.out.println(temp2.getName() + " is now contested.");
                     newlyContested.add(temp2);
                              
                     // set the alignment of a true neutral territory to be against whoever's fighting them
                     if(temp2.getAlignment().getName().equals("none"))
                     {
                        if(armies2.get(0).getController().isCentralPower())
                           temp2.setAlignment(UK);
                        else
                           temp2.setAlignment(GERMANY);
                     }
                              
                     String mobAlignment = "";
                     Country temp3 = new Country();
                     // if the neutral units are central-aligned
                     if(temp2.getAlignment().isCentralPower())
                     {
                        while(temp3.getName().equals("none"))
                        {
                           System.out.println("Will this army belong to the German Empire, Austria-Hungary, or the Ottoman Empire? (central powers get to choose)");
                           mobAlignment = input.nextLine().toLowerCase();
                           if(mobAlignment.equals("german empire"))
                              temp3 = GERMANY;
                           if(mobAlignment.equals("austria-hungary"))
                              temp3 = AUSTRIA_HUNGARY;
                           if(mobAlignment.equals("ottoman empire"))
                              temp3 = OTTOMAN_EMPIRE;
                        }
                     }
                     // if the neutral units are allied-aligned
                     else
                     {
                        while(temp3.getName().equals("none"))
                        {
                           System.out.println("Will this army belong to the United Kingdom, France, Russian Empire, Kingdom of Italy, or the United States of America? (allied powers get to choose)");
                           mobAlignment = input.nextLine().toLowerCase();
                           if(mobAlignment.equals("united kingdom"))
                              temp3 = UK;
                           if(mobAlignment.equals("france"))
                              temp3 = FRANCE;
                           if(mobAlignment.equals("russian empire"))
                              temp3 = RUSSIA;
                           if(mobAlignment.equals("kingdom of italy"))
                              temp3 = ITALY;
                           if(mobAlignment.equals("united states of america"))
                              temp3 = USA;
                        }
                     }
                     temp2.enemyMobilize(temp2.getAlignment());
                  }
               }
            }
            
            // phase 3: conduct combat
            phase = 3;
            // for each territory on the board
            for(int x = 0; x < board.length; x++) 
            {
               // figure out if this territory contains the current player's troops
               ArrayList<Army> armies = new ArrayList<Army>();
               boolean containsTroops = false;
               if(curr.isCentralPower())
                  armies = board[x].getCentralPowers();
               else
                  armies = board[x].getAlliedPowers();
                        
               for(int k = 0; k < armies.size(); k++)
               {
                  if(armies.get(k).getController().equals(curr))
                  {
                     containsTroops = true;
                     break;
                  }
               }
               // if this territory is contested and contains the current player's troops
               if(board[x].isContested() && containsTroops)
               {
                  // figure out if this territory became contested this turn
                  boolean isNewlyContested = false;
                  for(int j = 0; j < newlyContested.size(); j++)
                  {
                     if(newlyContested.get(j).equals(board[x]))
                     {
                        isNewlyContested = true;
                        break;
                     }
                  }
                  if(isNewlyContested)
                  {
                     System.out.println("\nBattle in " + loc.getName() + "\n--------------------------");
                     Battle carnage = new Battle(loc, curr);
                     carnage.landBattle();
                     loc.removeEmptyArmies();
                  }
                  else
                  {
                     String combatOccurs = "";
                     while(true)
                     {
                        System.out.println("Would you like combat to happen in " + board[i].getName() + "? (y/n)");
                        combatOccurs = input.next().toLowerCase();
                        if(combatOccurs.equals("y"))
                        {
                           System.out.println("\nBattle in " + loc.getName() + "\n--------------------------");
                           Battle carnage = new Battle(loc, curr);
                           carnage.landBattle();
                           loc.removeEmptyArmies();
                           break;
                        }
                        else if(combatOccurs.equals("n"))
                           break;
                        // else - ask again until the answer is 'y' or 'n'
                     }
                  }
               }
            }
            newlyContested = new ArrayList(); // resets the list
            
            // phase 4: mobilize new units
            phase = 4;
            // add the troops to this country's capital, have to brute force it unfortunately
            if(curr.equals(AUSTRIA_HUNGARY))
            {
               if(!producedUnits.isEmpty())
               {
                  if(VIE.getController().equals(curr))
                  {
                     VIE.addTroops(curr, INFANTRY, producedUnits.getInfantry());
                     VIE.addTroops(curr, ARTILLERY, producedUnits.getArtillery());
                     VIE.addTroops(curr, TANK, producedUnits.getTanks());
                     VIE.addTroops(curr, FIGHTER, producedUnits.getFighters());
                     System.out.println(producedUnits.getInfantry() + " infantry, " + producedUnits.getArtillery() + " artillery, " + producedUnits.getTanks() + " tanks, and " + producedUnits.getFighters() + " fighters produced in Vienna.");
                  }
                  else
                     System.out.println("You don't control your capital, so your troops will not be produced.");
               }
               if(!producedShips.isEmpty())
               {
                  if(SZ18.getController().equals(curr))
                  {
                     SZ18.addTroops(curr, BATTLESHIP, producedShips.getShip(BATTLESHIP));
                     SZ18.addTroops(curr, CRUISER, producedShips.getShip(CRUISER));
                     SZ18.addTroops(curr, SUBMARINE, producedShips.getShip(SUBMARINE));
                     SZ18.addTroops(curr, TRANSPORT, producedShips.getShip(TRANSPORT));
                     System.out.println(producedShips.getShip(BATTLESHIP) + " battleships, " + producedShips.getShip(CRUISER) + " cruisers, " + producedShips.getShip(SUBMARINE) + " submarines, and " + producedShips.getShip(TRANSPORT) + " transports produced in Sea Zone 18.");
                  }
                  else
                     System.out.println("You don't control your sea port, so your troops will not be produced.");
               }
            }
            if(curr.equals(RUSSIA))
            {
               if(!producedUnits.isEmpty())
               {
                  if(MOS.getController().equals(curr))
                  {
                     MOS.addTroops(curr, INFANTRY, producedUnits.getInfantry());
                     MOS.addTroops(curr, ARTILLERY, producedUnits.getArtillery());
                     MOS.addTroops(curr, TANK, producedUnits.getTanks());
                     MOS.addTroops(curr, FIGHTER, producedUnits.getFighters());
                     System.out.println(producedUnits.getInfantry() + " infantry, " + producedUnits.getArtillery() + " artillery, " + producedUnits.getTanks() + " tanks, and " + producedUnits.getFighters() + " fighters produced in Moscow.");
                  }
                  else
                     System.out.println("You don't control your capital, so your troops will not be produced.");
               }
               if(!producedShips.isEmpty())
               {
                  // SZ6 or SZ12 or SZ21
                  int battleships6 = -1;
                  int cruisers6 = -1;
                  int submarines6 = -1;
                  int transports6 = -1;
                  int battleships12 = -1;
                  int cruisers12 = -1;
                  int submarines12 = -1;
                  int transports12 = -1;
                  int battleshipsMax = producedShips.getShip(BATTLESHIP);
                  int cruisersMax = producedShips.getShip(CRUISER);
                  int submarinesMax = producedShips.getShip(SUBMARINE);
                  int transportsMax = producedShips.getShip(TRANSPORT);
                  if(SZ6.getController().equals(curr))
                  {
                     System.out.println("Choose which troops will be produced in Sea Zone 6.");
                     if(battleshipsMax > 0)
                     {
                        while(battleships6 < 0 || battleships6 > battleshipsMax)
                        {
                           System.out.println("How many battleships will be produced in Sea Zone 6? (max " + battleshipsMax + ")");
                           battleships6 = input.nextInt();
                        }
                        battleshipsMax -= battleships6;
                     }
                     if(cruisersMax > 0)
                     {
                        while(cruisers6 < 0 || cruisers6 > cruisersMax)
                        {
                           System.out.println("How many cruisers will be produced in Sea Zone 6? (max " + cruisersMax + ")");
                           cruisers6 = input.nextInt();
                        }
                        cruisersMax -= cruisers6;
                     }
                     if(submarinesMax > 0)
                     {
                        while(submarines6 < 0 || submarines6 > submarinesMax)
                        {
                           System.out.println("How many submarines will be produced in Sea Zone 6? (max " + submarinesMax + ")");
                           submarines6 = input.nextInt();
                        }
                        submarinesMax -= submarines6;
                     }
                     if(transportsMax > 0)
                     {
                        while(transports6 < 0 || transports6 > transportsMax)
                        {
                           System.out.println("How many transports will be produced in Sea Zone 6? (max " + transportsMax + ")");
                           transports6 = input.nextInt();
                        }
                        transportsMax -= transports6;
                     }
                  }
                  if(SZ12.getController().equals(curr) && (battleshipsMax > 0 || cruisersMax > 0 || submarinesMax > 0 || transportsMax > 0))
                  {
                     System.out.println("Now choose which troops will be produced in Sea Zone 12.");
                     if(battleshipsMax > 0)
                     {
                        while(battleships12 < 0 || battleships12 > battleshipsMax)
                        {
                           System.out.println("How many battleships will be produced in Sea Zone 12? (max " + battleshipsMax + ")");
                           battleships12 = input.nextInt();
                        }
                        battleshipsMax -= battleships12;
                     }
                     if(cruisersMax > 0)
                     {
                        while(cruisers12 < 0 || cruisers12 > cruisersMax)
                        {
                           System.out.println("How many cruisers will be produced in Sea Zone 12? (max " + cruisersMax + ")");
                           cruisers12 = input.nextInt();
                        }
                        cruisersMax -= cruisers12;
                     }
                     if(submarinesMax > 0)
                     {
                        while(submarines12 < 0 || submarines12 > submarinesMax)
                        {
                           System.out.println("How many submarines will be produced in Sea Zone 12? (max " + submarinesMax + ")");
                           submarines12 = input.nextInt();
                        }
                        submarinesMax -= submarines12;
                     }
                     if(transportsMax > 0)
                     {
                        while(transports12 < 0 || transports12 > transportsMax)
                        {
                           System.out.println("How many transports will be produced in Sea Zone 12? (max " + transportsMax + ")");
                           transports12 = input.nextInt();
                        }
                        transportsMax -= transports12;
                     }
                  }
                  if(battleships6 < 0)
                     battleships6 = 0;
                  if(cruisers6 < 0)
                     cruisers6 = 0;
                  if(submarines6 < 0)
                     submarines6 = 0;
                  if(transports6 < 0)
                     transports6 = 0;
                  if(battleships12 < 0)
                     battleships12 = 0;
                  if(cruisers12 < 0)
                     cruisers12 = 0;
                  if(submarines12 < 0)
                     submarines12 = 0;
                  if(transports12 < 0)
                     transports12 = 0;
                  
                  if(SZ6.getController().equals(curr))
                  {
                     SZ6.addTroops(curr, BATTLESHIP, battleships6);
                     SZ6.addTroops(curr, CRUISER, cruisers6);
                     SZ6.addTroops(curr, SUBMARINE, submarines6);
                     SZ6.addTroops(curr, TRANSPORT, transports6);
                     System.out.println(battleships6 + " battleships, " + cruisers6 + " cruisers, " + submarines6 + " submarines, and " + transports6 + " transports produced in Sea Zone 6.");
                  }
                  
                  if(SZ12.getController().equals(curr))
                  {
                     SZ12.addTroops(curr, BATTLESHIP, battleships12);
                     SZ12.addTroops(curr, CRUISER, cruisers12);
                     SZ12.addTroops(curr, SUBMARINE, submarines12);
                     SZ12.addTroops(curr, TRANSPORT, transports12);
                     System.out.println(battleships12 + " battleships, " + cruisers12 + " cruisers, " + submarines12 + " submarines, and " + transports12 + " transports produced in Sea Zone 12.");
                  }
                  
                  if(SZ21.getController().equals(curr))
                  {
                     SZ21.addTroops(curr, BATTLESHIP, battleshipsMax);
                     SZ21.addTroops(curr, CRUISER, cruisersMax);
                     SZ21.addTroops(curr, SUBMARINE, submarinesMax);
                     SZ21.addTroops(curr, TRANSPORT, transportsMax);
                     System.out.println(battleshipsMax + " battleships, " + cruisersMax + " cruisers, " + submarinesMax + " submarines, and " + transportsMax + " transports produced in Sea Zone 21.");
                  }
               }
               
            }
            if(curr.equals(GERMANY))
            {
               if(!producedUnits.isEmpty())
               {
                  if(BER.getController().equals(curr))
                  {
                     BER.addTroops(curr, INFANTRY, producedUnits.getInfantry());
                     BER.addTroops(curr, ARTILLERY, producedUnits.getArtillery());
                     BER.addTroops(curr, TANK, producedUnits.getTanks());
                     BER.addTroops(curr, FIGHTER, producedUnits.getFighters());
                     System.out.println(producedUnits.getInfantry() + " infantry, " + producedUnits.getArtillery() + " artillery, " + producedUnits.getTanks() + " tanks, and " + producedUnits.getFighters() + " fighters produced in Berlin.");
                  }
                  else
                     System.out.println("You don't control your capital, so your troops will not be produced.");
               }
               // SZ10 or SZ11
               if(!producedShips.isEmpty())
               {
                  int battleships = -1;
                  int cruisers = -1;
                  int submarines = -1;
                  int transports = -1;
                  int battleshipsMax = producedShips.getShip(BATTLESHIP);
                  int cruisersMax = producedShips.getShip(CRUISER);
                  int submarinesMax = producedShips.getShip(SUBMARINE);
                  int transportsMax = producedShips.getShip(TRANSPORT);
                  if(SZ10.getController().equals(curr) && !SZ11.getController().equals(curr))
                  {
                     battleships = battleshipsMax;
                     cruisers = cruisersMax;
                     submarines = submarinesMax;
                     transportsMax = transportsMax;
                  }
                  else if(!SZ10.getController().equals(curr) && SZ11.getController().equals(curr))
                  {
                  
                  }
                  else
                  {
                     System.out.println("Choose which troops will be produced in Sea Zone 10, the rest will be produced in Sea Zone 11.");
                     if(battleshipsMax > 0)
                     {
                        while(battleships < 0 || battleships > battleshipsMax)
                        {
                           System.out.println("How many battleships will be produced in Sea Zone 10? (max " + battleshipsMax + ")");
                           battleships = input.nextInt();
                        }
                        battleshipsMax -= battleships;
                     }
                     if(battleshipsMax > 0)
                     {
                        while(cruisers < 0 || cruisers > cruisersMax)
                        {
                           System.out.println("How many cruisers will be produced in Sea Zone 10? (max " + cruisersMax + ")");
                           cruisers = input.nextInt();
                        }
                        cruisersMax -= cruisers;
                     }
                     if(submarinesMax > 0)
                     {
                        while(submarines < 0 || submarines > submarinesMax)
                        {
                           System.out.println("How many submarines will be produced in Sea Zone 10? (max " + submarinesMax + ")");
                           submarines = input.nextInt();
                        }
                        submarinesMax -= submarines;
                     }
                     if(transportsMax > 0)
                     {
                        while(transports < 0 || transports > transportsMax)
                        {
                           System.out.println("How many transports will be produced in Sea Zone 10? (max " + transportsMax + ")");
                           transports = input.nextInt();
                        }
                        transportsMax -= transports;
                     }
                  }
                  if(battleships < 0)
                     battleships = 0;
                  if(cruisers < 0)
                     cruisers = 0;
                  if(submarines < 0)
                     submarines = 0;
                  if(transports < 0)
                     transports = 0;
                  if(SZ10.getController().equals(curr))
                  {
                     SZ10.addTroops(curr, BATTLESHIP, battleships);
                     SZ10.addTroops(curr, CRUISER, cruisers);
                     SZ10.addTroops(curr, SUBMARINE, submarines);
                     SZ10.addTroops(curr, TRANSPORT, transports);
                     System.out.println(battleships + " battleships, " + cruisers + " cruisers, " + submarines + " submarines, and " + transports + " transports produced in Sea Zone 10.");
                  }
                  if(SZ11.getController().equals(curr))
                  {
                     SZ11.addTroops(curr, BATTLESHIP, producedShips.getShip(BATTLESHIP) - battleships);
                     SZ11.addTroops(curr, CRUISER, producedShips.getShip(CRUISER) - cruisers);
                     SZ11.addTroops(curr, SUBMARINE, producedShips.getShip(SUBMARINE) - submarines);
                     SZ11.addTroops(curr, TRANSPORT, producedShips.getShip(TRANSPORT) - transports);
                     System.out.println((producedShips.getShip(BATTLESHIP) - battleships) + " battleships, " + (producedShips.getShip(CRUISER) - cruisers) + " cruisers, " + (producedShips.getShip(SUBMARINE) - submarines) + " submarines, and " + (producedShips.getShip(TRANSPORT) - transports) + " transports produced in Sea Zone 11.");
                  }
               }
            }
            if(curr.equals(FRANCE))
            {
               if(!producedUnits.isEmpty())
               {
                  if(PAR.getController().equals(curr))
                  {
                     PAR.addTroops(curr, INFANTRY, producedUnits.getInfantry());
                     PAR.addTroops(curr, ARTILLERY, producedUnits.getArtillery());
                     PAR.addTroops(curr, TANK, producedUnits.getTanks());
                     PAR.addTroops(curr, FIGHTER, producedUnits.getFighters());
                     System.out.println(producedUnits.getInfantry() + " infantry, " + producedUnits.getArtillery() + " artillery, " + producedUnits.getTanks() + " tanks, and " + producedUnits.getFighters() + " fighters produced in Paris.");
                  }
                  else
                     System.out.println("You don't control your capital, so your troops will not be produced.");
               }
               // SZ15 or SZ16
               int battleships = -1;
               int cruisers = -1;
               int submarines = -1;
               int transports = -1;
               int battleshipsMax = producedShips.getShip(BATTLESHIP);
               int cruisersMax = producedShips.getShip(CRUISER);
               int submarinesMax = producedShips.getShip(SUBMARINE);
               int transportsMax = producedShips.getShip(TRANSPORT);
               if(SZ15.getController().equals(curr) && !SZ16.getController().equals(curr))
               {
                  battleships = battleshipsMax;
                  cruisers = cruisersMax;
                  submarines = submarinesMax;
                  transportsMax = transportsMax;
               }
               else if(!SZ15.getController().equals(curr) && SZ16.getController().equals(curr))
               {
                  
               }
               else
               {
                  System.out.println("Choose which troops will be produced in Sea Zone 15, the rest will be produced in Sea Zone 16.");
                  if(battleshipsMax > 0)
                  {
                     while(battleships < 0 || battleships > battleshipsMax)
                     {
                        System.out.println("How many battleships will be produced in Sea Zone 15? (max " + battleshipsMax + ")");
                        battleships = input.nextInt();
                     }
                  }
                  if(cruisersMax > 0)
                  {
                     while(cruisers < 0 || cruisers > cruisersMax)
                     {
                        System.out.println("How many cruisers will be produced in Sea Zone 15? (max " + cruisersMax + ")");
                        cruisers = input.nextInt();
                     }
                  }
                  if(submarinesMax > 0)
                  {
                     while(submarines < 0 || submarines > submarinesMax)
                     {
                        System.out.println("How many submarines will be produced in Sea Zone 15? (max " + submarinesMax + ")");
                        submarines = input.nextInt();
                     }
                  }
                  if(transportsMax > 0)
                  {
                     while(transports < 0 || transports > transportsMax)
                     {
                        System.out.println("How many transports will be produced in Sea Zone 15? (max " + transportsMax + ")");
                        transports = input.nextInt();
                     }
                  }
               }
               if(battleships < 0)
                  battleships = 0;
               if(cruisers < 0)
                  cruisers = 0;
               if(submarines < 0)
                  submarines = 0;
               if(transports < 0)
                  transports = 0;
                  
               if(SZ15.getController().equals(curr))
               {
                  SZ15.addTroops(curr, BATTLESHIP, battleships);
                  SZ15.addTroops(curr, CRUISER, cruisers);
                  SZ15.addTroops(curr, SUBMARINE, submarines);
                  SZ15.addTroops(curr, TRANSPORT, transports);
                  System.out.println(battleships + " battleships, " + cruisers + " cruisers, " + submarines + " submarines, and " + transports + " transports produced in Sea Zone 15.");
               }
               if(SZ16.getController().equals(curr))
               {
                  SZ16.addTroops(curr, BATTLESHIP, producedShips.getShip(BATTLESHIP) - battleships);
                  SZ16.addTroops(curr, CRUISER, producedShips.getShip(CRUISER) - cruisers);
                  SZ16.addTroops(curr, SUBMARINE, producedShips.getShip(SUBMARINE) - submarines);
                  SZ16.addTroops(curr, TRANSPORT, producedShips.getShip(TRANSPORT) - transports);
                  System.out.println((producedShips.getShip(BATTLESHIP) - battleships) + " battleships, " + (producedShips.getShip(CRUISER) - cruisers) + " cruisers, " + (producedShips.getShip(SUBMARINE) - submarines) + " submarines, and " + (producedShips.getShip(TRANSPORT) - transports) + " transports produced in Sea Zone 16.");
               }
            }
            if(curr.equals(UK))
            {
               // LON or IND
               int inf = -1;
               int art = -1;
               int tank = -1;
               int fig = -1;
               if(LON.getController().equals(curr) && !IND.getController().equals(curr))
               {
                  inf = producedUnits.getInfantry();
                  art = producedUnits.getArtillery();
                  tank = producedUnits.getTanks();
                  fig = producedUnits.getFighters();
               }
               else if(!LON.getController().equals(curr) && IND.getController().equals(curr))
               {
                  inf = 0;
                  art = 0;
                  tank = 0;
                  fig = 0;
               }
               else
               {
                  System.out.println("Choose which troops will be produced in London, the rest will be produced in Bombay (India).");
                  while(inf < 0 || inf > producedUnits.getInfantry())
                  {
                     System.out.println("How many infantry will be produced in London? (max " + producedUnits.getInfantry() + ")");
                     inf = input.nextInt();
                  }
                  while(art < 0 || art > producedUnits.getArtillery())
                  {
                     System.out.println("How many artillery will be produced in London? (max " + producedUnits.getArtillery() + ")");
                     art = input.nextInt();
                  }
                  while(tank < 0 || tank > producedUnits.getTanks())
                  {
                     System.out.println("How many tanks will be produced in London? (max " + producedUnits.getTanks() + ")");
                     tank = input.nextInt();
                  }
                  while(fig < 0 || fig > producedUnits.getFighters())
                  {
                     System.out.println("How many fighters will be produced in London? (max " + producedUnits.getFighters() + ")");
                     fig = input.nextInt();
                  }
               }
               if(LON.getController().equals(curr))
               {
                  LON.addTroops(curr, INFANTRY, inf);
                  LON.addTroops(curr, ARTILLERY, art);
                  LON.addTroops(curr, TANK, tank);
                  LON.addTroops(curr, FIGHTER, fig);
                  System.out.println(inf + " infantry, " + art + " artillery, " + tank + " tanks, and " + fig + " fighters produced in London.");
               }
               if(IND.getController().equals(curr))
               {
                  IND.addTroops(curr, INFANTRY, producedUnits.getInfantry() - inf);
                  IND.addTroops(curr, ARTILLERY, producedUnits.getArtillery() - art);
                  IND.addTroops(curr, TANK, producedUnits.getTanks() - tank);
                  IND.addTroops(curr, FIGHTER, producedUnits.getFighters() - fig);
                  System.out.println((producedUnits.getInfantry() - inf) + " infantry, " + (producedUnits.getArtillery() - art) + " artillery, " + (producedUnits.getTanks() - tank) + " tanks, and " + (producedUnits.getFighters() - fig) + " fighters produced in Bombay (India).");
               }
               // SZ8 or SZ9
               int battleships = -1;
               int cruisers = -1;
               int submarines = -1;
               int transports = -1;
               int battleshipsMax = producedShips.getShip(BATTLESHIP);
               int cruisersMax = producedShips.getShip(CRUISER);
               int submarinesMax = producedShips.getShip(SUBMARINE);
               int transportsMax = producedShips.getShip(TRANSPORT);
               if(SZ8.getController().equals(curr) && !SZ9.getController().equals(curr))
               {
                  battleships = battleshipsMax;
                  cruisers = cruisersMax;
                  submarines = submarinesMax;
                  transportsMax = transportsMax;
               }
               else if(!SZ8.getController().equals(curr) && SZ9.getController().equals(curr))
               {
                  
               }
               else
               {
                  System.out.println("Choose which troops will be produced in Sea Zone 8, the rest will be produced in Sea Zone 9.");
                  if(battleshipsMax > 0)
                  {
                     while(battleships < 0 || battleships > battleshipsMax)
                     {
                        System.out.println("How many battleships will be produced in Sea Zone 8? (max " + battleshipsMax + ")");
                        battleships = input.nextInt();
                     }
                  }
                  if(cruisersMax > 0)
                  {
                     while(cruisers < 0 || cruisers > cruisersMax)
                     {
                        System.out.println("How many cruisers will be produced in Sea Zone 8? (max " + cruisersMax + ")");
                        cruisers = input.nextInt();
                     }
                  }
                  if(submarinesMax > 0)
                  {
                     while(submarines < 0 || submarines > submarinesMax)
                     {
                        System.out.println("How many submarines will be produced in Sea Zone 8? (max " + submarinesMax + ")");
                        submarines = input.nextInt();
                     }
                  }
                  if(transportsMax > 0)
                  {
                     while(transports < 0 || transports > transportsMax)
                     {
                        System.out.println("How many transports will be produced in Sea Zone 8? (max " + transportsMax + ")");
                        transports = input.nextInt();
                     }
                  }
               }
               if(battleships < 0)
                  battleships = 0;
               if(cruisers < 0)
                  cruisers = 0;
               if(submarines < 0)
                  submarines = 0;
               if(transports < 0)
                  transports = 0;
               
               if(SZ8.getController().equals(curr))
               {
                  SZ8.addTroops(curr, BATTLESHIP, battleships);
                  SZ8.addTroops(curr, CRUISER, cruisers);
                  SZ8.addTroops(curr, SUBMARINE, submarines);
                  SZ8.addTroops(curr, TRANSPORT, transports);
                  System.out.println(battleships + " battleships, " + cruisers + " cruisers, " + submarines + " submarines, and " + transports + " transports produced in Sea Zone 8.");
               }
               if(SZ9.getController().equals(curr))
               {
                  SZ9.addTroops(curr, BATTLESHIP, producedShips.getShip(BATTLESHIP) - battleships);
                  SZ9.addTroops(curr, CRUISER, producedShips.getShip(CRUISER) - cruisers);
                  SZ9.addTroops(curr, SUBMARINE, producedShips.getShip(SUBMARINE) - submarines);
                  SZ9.addTroops(curr, TRANSPORT, producedShips.getShip(TRANSPORT) - transports);
                  System.out.println((producedShips.getShip(BATTLESHIP) - battleships) + " battleships, " + (producedShips.getShip(CRUISER) - cruisers) + " cruisers, " + (producedShips.getShip(SUBMARINE) - submarines) + " submarines, and " + (producedShips.getShip(TRANSPORT) - transports) + " transports produced in Sea Zone 9.");
               }
            }
            if(curr.equals(OTTOMAN_EMPIRE))
            {
               CON.addTroops(curr, INFANTRY, producedUnits.getInfantry());
               CON.addTroops(curr, ARTILLERY, producedUnits.getArtillery());
               CON.addTroops(curr, TANK, producedUnits.getTanks());
               CON.addTroops(curr, FIGHTER, producedUnits.getFighters());
               System.out.println(producedUnits.getInfantry() + " infantry, " + producedUnits.getArtillery() + " artillery, " + producedUnits.getTanks() + " tanks, and " + producedUnits.getFighters() + " fighters produced in Constantinople.");
               // SZ20 or SZ20A
               int battleships = -1;
               int cruisers = -1;
               int submarines = -1;
               int transports = -1;
               System.out.println("Choose which troops will be produced in Sea Zone 20, the rest will be produced in Sea Zone 20A.");
               int battleshipsMax = producedShips.getShip(BATTLESHIP);
               int cruisersMax = producedShips.getShip(CRUISER);
               int submarinesMax = producedShips.getShip(SUBMARINE);
               int transportsMax = producedShips.getShip(TRANSPORT);
               if(battleshipsMax > 0)
               {
                  while(battleships < 0 || battleships > battleshipsMax)
                  {
                     System.out.println("How many battleships will be produced in Sea Zone 20? (max " + battleshipsMax + ")");
                     battleships = input.nextInt();
                  }
               }
               if(cruisersMax > 0)
               {
                  while(cruisers < 0 || cruisers > cruisersMax)
                  {
                     System.out.println("How many cruisers will be produced in Sea Zone 20? (max " + cruisersMax + ")");
                     cruisers = input.nextInt();
                  }
               }
               if(submarinesMax > 0)
               {
                  while(submarines < 0 || submarines > submarinesMax)
                  {
                     System.out.println("How many submarines will be produced in Sea Zone 20? (max " + submarinesMax + ")");
                     submarines = input.nextInt();
                  }
               }
               if(transportsMax > 0)
               {
                  while(transports < 0 || transports > transportsMax)
                  {
                     System.out.println("How many transports will be produced in Sea Zone 20? (max " + transportsMax + ")");
                     transports = input.nextInt();
                  }
               }
               if(battleships < 0)
                  battleships = 0;
               if(cruisers < 0)
                  cruisers = 0;
               if(submarines < 0)
                  submarines = 0;
               if(transports < 0)
                  transports = 0;
               SZ8.addTroops(curr, BATTLESHIP, battleships);
               SZ8.addTroops(curr, CRUISER, cruisers);
               SZ8.addTroops(curr, SUBMARINE, submarines);
               SZ8.addTroops(curr, TRANSPORT, transports);
               System.out.println(battleships + " battleships, " + cruisers + " cruisers, " + submarines + " submarines, and " + transports + " transports produced in Sea Zone 20.");
               
               SZ9.addTroops(curr, BATTLESHIP, producedShips.getShip(BATTLESHIP) - battleships);
               SZ9.addTroops(curr, CRUISER, producedShips.getShip(CRUISER) - cruisers);
               SZ9.addTroops(curr, SUBMARINE, producedShips.getShip(SUBMARINE) - submarines);
               SZ9.addTroops(curr, TRANSPORT, producedShips.getShip(TRANSPORT) - transports);
               System.out.println((producedShips.getShip(BATTLESHIP) - battleships) + " battleships, " + (producedShips.getShip(CRUISER) - cruisers) + " cruisers, " + (producedShips.getShip(SUBMARINE) - submarines) + " submarines, and " + (producedShips.getShip(TRANSPORT) - transports) + " transports produced in Sea Zone 20A.");
            }
            if(curr.equals(ITALY))
            {
               ROM.addTroops(curr, INFANTRY, producedUnits.getInfantry());
               ROM.addTroops(curr, ARTILLERY, producedUnits.getArtillery());
               ROM.addTroops(curr, TANK, producedUnits.getTanks());
               ROM.addTroops(curr, FIGHTER, producedUnits.getFighters());
               System.out.println(producedUnits.getInfantry() + " infantry, " + producedUnits.getArtillery() + " artillery, " + producedUnits.getTanks() + " tanks, and " + producedUnits.getFighters() + " fighters produced in Rome.");
               // SZ17
               SZ17.addTroops(curr, BATTLESHIP, producedShips.getShip(BATTLESHIP));
               SZ17.addTroops(curr, CRUISER, producedShips.getShip(CRUISER));
               SZ17.addTroops(curr, SUBMARINE, producedShips.getShip(SUBMARINE));
               SZ17.addTroops(curr, TRANSPORT, producedShips.getShip(TRANSPORT));
               System.out.println(producedShips.getShip(BATTLESHIP) + " battleships, " + producedShips.getShip(CRUISER) + " cruisers, " + producedShips.getShip(SUBMARINE) + " submarines, and " + producedShips.getShip(TRANSPORT) + " transports produced in Sea Zone 17.");
            }
            if(curr.equals(USA))
            {
               WAS.addTroops(curr, INFANTRY, producedUnits.getInfantry());
               WAS.addTroops(curr, ARTILLERY, producedUnits.getArtillery());
               WAS.addTroops(curr, TANK, producedUnits.getTanks());
               WAS.addTroops(curr, FIGHTER, producedUnits.getFighters());
               System.out.println(producedUnits.getInfantry() + " infantry, " + producedUnits.getArtillery() + " artillery, " + producedUnits.getTanks() + " tanks, and " + producedUnits.getFighters() + " fighters produced in Washington.");
               // SZ1
               SZ1.addTroops(curr, BATTLESHIP, producedShips.getShip(BATTLESHIP));
               SZ1.addTroops(curr, CRUISER, producedShips.getShip(CRUISER));
               SZ1.addTroops(curr, SUBMARINE, producedShips.getShip(SUBMARINE));
               SZ1.addTroops(curr, TRANSPORT, producedShips.getShip(TRANSPORT));
               System.out.println(producedShips.getShip(BATTLESHIP) + " battleships, " + producedShips.getShip(CRUISER) + " cruisers, " + producedShips.getShip(SUBMARINE) + " submarines, and " + producedShips.getShip(TRANSPORT) + " transports produced in Sea Zone 1.");
            }
            // remove the troops from producedUnits and producedShips
            producedUnits.addTroops(INFANTRY, -1 * producedUnits.getInfantry());
            producedUnits.addTroops(ARTILLERY, -1 * producedUnits.getArtillery());
            producedUnits.addTroops(TANK, -1 * producedUnits.getTanks());
            producedUnits.addTroops(FIGHTER, -1 * producedUnits.getFighters());
            
            producedShips.addTroops(BATTLESHIP, -1 * producedShips.getShip(BATTLESHIP));
            producedShips.addTroops(CRUISER, -1 * producedShips.getShip(CRUISER));
            producedShips.addTroops(SUBMARINE, -1 * producedShips.getShip(SUBMARINE));
            producedShips.addTroops(TRANSPORT, -1 * producedShips.getShip(TRANSPORT));
            
            // phase 5: collect income
            phase = 5;
            boolean capitalControlled = false;
            if(curr.equals(AUSTRIA_HUNGARY) && VIE.getController().equals(AUSTRIA_HUNGARY)) // if this country controls the capital they started with
               capitalControlled = true; // IPCs are produced at the very end of the turn.
            else if(curr.equals(RUSSIA) && MOS.getController().equals(RUSSIA))
               capitalControlled = true;
            else if(curr.equals(GERMANY) && BER.getController().equals(GERMANY))
               capitalControlled = true;
            else if(curr.equals(FRANCE) && PAR.getController().equals(FRANCE))
               capitalControlled = true;
            else if(curr.equals(UK) && LON.getController().equals(UK))
               capitalControlled = true;
            else if(curr.equals(OTTOMAN_EMPIRE) && CON.getController().equals(OTTOMAN_EMPIRE))
               capitalControlled = true;
            else if(curr.equals(ITALY) && ROM.getController().equals(ITALY))
               capitalControlled = true;
            else if(curr.equals(USA) && WAS.getController().equals(USA))
               capitalControlled = true;
            
            if(capitalControlled)
               curr.changeCredits(curr.getProduction());
            System.out.println("You produced " + curr.getProduction() + " IPCs. You have " + curr.getCredits() + " IPCs total.\n\n");
         } // end of a round (each country takes their turn)
      
            // win conditions
         if(centralCapsTaken >= 2 && !BER.getController().isCentralPower()) // 2+ central caps are taken and one of them is Berlin
         {
            winner = ALLIED;
            break;
         }
         else if(alliedCapsTaken >= 2 && (LON.getController().isCentralPower() || PAR.getController().isCentralPower())) // 2+ allied caps are taken and one of them is London or Paris
         {
            winner = CENTRAL;
            break;
         }
      }
   }
   
   public static int getPhase()
   {
      return phase;
   }
   
   public static boolean getCountryClicked()
   {
      return countryClicked;
   }
   
   public static void setCountryClicked(boolean b)
   {
      countryClicked = b;
   }
   
   // GARBAGE COLLECTION
   public static void garbageCollection(Territory[] board)
   {
      for(int s = 0; s < board.length; s++)
      {
         ArrayList<Army> centralPowers = board[s].getCentralPowers();
         for(int a = 0; a < centralPowers.size(); a++)
         {
            if(centralPowers.get(a).isEmpty())
            {
               centralPowers.remove(a);
               a--;
            }
         }  
         board[s].setCentralPowers(centralPowers);
                  
         ArrayList<Army> alliedPowers = board[s].getAlliedPowers();
         for(int a = 0; a < alliedPowers.size(); a++)
         {
            if(alliedPowers.get(a).isEmpty())
            {
               alliedPowers.remove(a);
               a--;
            }
         }  
         board[s].setAlliedPowers(alliedPowers);
      }
   }
   
   public static Territory getTerritory(String name)
   {
      for(int k = 0; k < board.length; k++)
      {
         if(board[k].getName().toLowerCase().equals(name.toLowerCase()))
            return board[k];
      }
      return new Territory();
   }
}
