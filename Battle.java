import java.util.*;
public class Battle
{
   Territory battleSite;
   SeaZone seaSite;
   Country current;
   public Battle(Territory t, Country curr)
   {
      battleSite = t;
      current = curr;
   }
   public Battle(SeaZone t, Country curr)
   {
      seaSite = t;
      current = curr;
   }
   public void landBattle()
   {
      Scanner input = new Scanner(System.in);
      Army attacker;
      ArrayList<Army> defender;
      if(current.isCentralPower())
      {
         attacker = battleSite.getCentralPower(current);  
         defender = battleSite.getAlliedPowers();
      }
      else
      {
         attacker = battleSite.getAlliedPower(current);
         defender = battleSite.getCentralPowers();
      }
      int aair = attacker.getFighters(); // Start of air battles
      ArrayList<Integer> indexOfAirPowers = new ArrayList<Integer>();
      int totalDefendingPlanes = 0;
      for(int i = 0; i < defender.size(); i++)
      {
         if(defender.get(i).getFighters() != 0)
         {
            indexOfAirPowers.add(i);
            totalDefendingPlanes += defender.get(i).getFighters();
         }
      }
   
      while(aair >= 0 && !indexOfAirPowers.isEmpty())
      {
         int attackerHits = 0;
         int defenderHits = 0;
         for(int i = 0; i < aair; i++)
         {
            int roll = (int)(Math.random()*6+1);
            if(roll<=2)
               attackerHits++;
         }
         for(int i = 0; i < totalDefendingPlanes; i++)
         {
            int roll = (int)(Math.random()*6+1);
            if(roll<=2)
               defenderHits++;
         }
         System.out.println("The attackers have scored " + attackerHits + " hits. The defenders have scored " + defenderHits + " hits.");
         aair -= defenderHits;
         attacker.addTroops(3, -defenderHits);
         battleSite.addTroops(current, 3, -defenderHits);
         if(totalDefendingPlanes - attackerHits <= 0)
         {
            for(int i = 0; i < indexOfAirPowers.size(); i++)
            {
               defender.get(indexOfAirPowers.get(i)).addTroops(3, -attackerHits);
            }
         }
         else if(indexOfAirPowers.size() == 1)
         {
            defender.get(indexOfAirPowers.get(0)).addTroops(3, -attackerHits);
         }
         else
         {
            System.out.println("You must choose which planes to eliminate.");
            int hitsToAssign = attackerHits;
            while(hitsToAssign > 0)
            {
               System.out.println("You have " + hitsToAssign + " hits to remove.");
               for(int i = 0; i < indexOfAirPowers.size(); i++)
               {
                  System.out.println("How many of " + defender.get(indexOfAirPowers.get(i)).getController().getName() + "'s planes do you want to remove?");
                  int remove = input.nextInt();
                  if(defender.get(indexOfAirPowers.get(i)).getFighters()-remove < 0)
                     System.out.println("Invalid input, not registered.");
                  else if(remove < 0)
                     System.out.println("Nice try.");
                  else
                  {
                     hitsToAssign -= remove;
                     defender.get(indexOfAirPowers.get(i)).addTroops(3, -remove);
                     battleSite.addTroops(defender.get(indexOfAirPowers.get(i)).getController(), 3, -remove);
                     if(defender.get(indexOfAirPowers.get(i)).getFighters() <= 0)
                        indexOfAirPowers.remove(i);
                  }
               }
            }
         }
      }
   
      // Now begins the "main" battle - artillery, tanks, infantry, planes. Combat runs for only one round.
      int attackingInfantry = attacker.getInfantry();
      int attackingArtillery = attacker.getArtillery();
      int attackingTanks = attacker.getTanks();
      int supportRemaining = attackingArtillery;
      int attackerHits = 0;
      int defenderHits = 0;
      for(int i = 0; i < attackingInfantry; i++) // Attacking infantry
      {
         if(supportRemaining != 0)
         {
            int roll = (int)(Math.random()*6+1);
            if(roll<=3)
               attackerHits++;
            supportRemaining--;
         }
         else
         {
            int roll = (int)(Math.random()*6+1);
            if(roll<=2)
               attackerHits++;
         }
      }    
      if(aair > 0) // Attacking artillery
      {
         for(int i = 0; i < attackingArtillery; i++)
         {
            int roll = (int)(Math.random()*6+1);
            if(roll<=4)
               attackerHits++;
         }
      }
      else
      {
         for(int i = 0; i < attackingArtillery; i++)
         {
            int roll = (int)(Math.random()*6+1);
            if(roll<=3)
               attackerHits++;
         }
      }
      for(int i = 0; i < attackingTanks; i++) // Attacking tanks
      {
         if(supportRemaining != 0)
         {
            int roll = (int)(Math.random()*6+1);
            if(roll<=3)
               attackerHits++;
            supportRemaining--;
         }
         else
         {
            int roll = (int)(Math.random()*6+1);
            if(roll<=2)
               attackerHits++;
         }
      }
      for(int i = 0; i < aair; i++) // Attacking planes
      {
         int roll = (int)(Math.random()*6+1);
         if(roll<=2)
            attackerHits++;
      }
   
      for(int j = 0; j < defender.size(); j++)
      {
         for(int i = 0; i < defender.get(j).getInfantry(); i++) // defending infantry
         {
            int roll = (int)(Math.random()*6+1);
            if(roll<=3)
               defenderHits++;
         }
         if(defender.get(j).getFighters() != 0) // Defending planes and artillery
         {
            for(int i = 0; i < defender.get(j).getArtillery(); i++)
            {
               int roll = (int)(Math.random()*6+1);
               if(roll<=4)
                  defenderHits++;
            }
         
            for(int i = 0; i < defender.get(j).getFighters(); i++)
            {
               int roll = (int)(Math.random()*6+1);
               if(roll<=2)
                  defenderHits++;
            }
         }
         for(int i = 0; i < defender.get(j).getTanks(); i++) // defending tanks
         {
            int roll = (int)(Math.random()*6+1);
            if(roll<=1)
               defenderHits++;
         }
      }
      defenderHits -= attacker.getTanks();
      if(defenderHits < 0)
         defenderHits = 0;
   
      System.out.println("The attackers have scored " + attackerHits + " hits. The defenders have scored " + defenderHits + " hits.");
      while(defenderHits > 0)
      {
         System.out.println("The attacker has hits to assign.");
         if(attackingInfantry + attackingArtillery + attackingTanks + aair - defenderHits <= 0)
         {
            attacker.addTroops(0, -defenderHits);
            attacker.addTroops(1, -defenderHits);
            attacker.addTroops(2, -defenderHits);
            attacker.addTroops(3, -defenderHits);
            System.out.println("The attacking army has been wiped out.");
            defenderHits = 0;
         }
         else
         {
            System.out.println("Current Army: " + attacker.toString());
            System.out.println("You have " + defenderHits + " hits left to assign.");
            System.out.println("Input 0 to remove infantry, 1 to remove artillery, 2 to remove tanks, and 3 to remove planes."); 
            int type = input.nextInt();
            System.out.println("How many of that troop would you like to remove?");
            int remove = input.nextInt();
            input.nextLine();
            if(remove < 0 || remove > attacker.getTroop(type))
               System.out.println("You cannot remove more troops than you have. Please try again.");
            else
            {
               attacker.addTroops(type, -remove);
               defenderHits -= remove;
               if(attacker.getInfantry() == 0 && (attacker.getFighters() !=0 || attacker.getArtillery() != 0 || attacker.getTanks() != 0))
               {
                  System.out.println("You cannot lose ALL of your infantry before other units; at least one must remain. We will remove all but one.");
                  defenderHits++;
                  attacker.addTroops(0, 1);
                  battleSite.addTroops(current, 0, 1);
               }
            }
         }
      }
      while(attackerHits > 0)
      {
         System.out.println("The defender(s) have hits to assign.");
         for(int i = 0; i < defender.size(); i++)
         {
            if(defender.get(i).isEmpty())
               defender.remove(i);
         }
         String nombre = "";
         if(defender.size() > 1)
         {
            System.out.println("The following countries have defenders in the battle: ");
            for(int i = 0; i < defender.size(); i++)
            {
               System.out.println(defender.get(i).getController().getName());
            }
            System.out.println("What country's army would you like to assign some hits to?");
            nombre = input.nextLine().toLowerCase();
         }
         else // only 1 country defending
         {
            nombre = defender.get(0).getController().getName().toLowerCase();
            if(defender.get(0).getInfantry() + defender.get(0).getArtillery() + defender.get(0).getTanks() + defender.get(0).getFighters() - attackerHits <= 0)
            {
               defender.get(0).addTroops(0, -attackerHits);
               defender.get(0).addTroops(1, -attackerHits);
               defender.get(0).addTroops(2, -attackerHits);
               defender.get(0).addTroops(3, -attackerHits);
               System.out.println("The last defending army has been wiped out.");
               attackerHits = 0;
               break;
            }
         }
         for(int i = 0; i < defender.size(); i++)
         {
            if(nombre.equals(defender.get(i).getController().getName().toLowerCase()))
            {
               System.out.println("Current Army: " + defender.get(i).toString());
               System.out.println("You have " + attackerHits + " hits left to assign.");
               System.out.println("Input 0 to remove infantry, 1 to remove artillery, 2 to remove tanks, and 3 to remove planes."); 
               int type = input.nextInt();
               System.out.println("How many of that troop would you like to remove?");
               int remove = input.nextInt();
               input.nextLine();
               if(remove < 0 || remove > defender.get(i).getTroop(type))
                  System.out.println("You cannot remove more troops than you have. Please try again.");
               else
               {
                  defender.get(i).addTroops(type, -remove);
                  attackerHits -= remove;
                  if(defender.get(i).getInfantry() == 0 && (defender.get(i).getFighters() !=0 || defender.get(i).getArtillery() != 0 || defender.get(i).getTanks() != 0))
                  {
                     System.out.println("You cannot lose ALL of your infantry before other units; at least one must remain. We will remove all but one.");
                     attackerHits++;
                     defender.get(i).addTroops(0, 1);
                  }
               }
               break;
            }
         }
         if(defender.size() == 0)
            break;
      }
   }

   public boolean seaBattle()
   {
      Scanner input = new Scanner(System.in);
      Fleet attacker;
      ArrayList<Fleet> defender;
      if(current.isCentralPower())
      {
         attacker = seaSite.getAttackerNaval(current);  
         defender = seaSite.getAlliedNaval();
      }
      else
      {
         attacker = seaSite.getAttackerNaval(current);
         defender = seaSite.getCentralNaval();
      }
      // Attacker rolls for hits
      int attackerHits = 0;
      int defenderHits = 0;
      int attackerFleetSize = attacker.getShip(4)+attacker.getShip(5)+attacker.getShip(6)+attacker.getDamagedBattleships();
      int numAttackSubmergedThisTurn = 0;
      int numAttackSubmergedPreviousTurns = 0;
      ArrayList<Fleet> defendersSubmergedThisTurn = new ArrayList();
      ArrayList<Fleet> defendersSubmergedPreviousTurns = new ArrayList();
      while(defender.size() != 0 && attackerFleetSize > 0)
      {
         System.out.println("The attacker will now decide if they wish to submerge submarines. Submerging will take the ships out of the combat after this round, but they are vulnerable for one round and will not fire in this round.");
         System.out.println("You have " + attacker.getShip(6) + " submarines. How many would you like to submerge?");
         int z = input.nextInt();
         if(z < 0 || z > attacker.getShip(6))
            System.out.println("Invalid number of submarines, nice try.");
         else
         {
            numAttackSubmergedThisTurn += z; 
         }

         System.out.println("The defenders will now make submerging decisions.");
         for(int i = 0; i < defender.size(); i++)
         {
            if(defender.get(i).getShip(6)!= 0)
            {
               System.out.println(defender.get(i).getController().getName() + " has " + defender.get(i).getShip(6) + " submarines.");
               System.out.println("How many do you want to submerge?");
               z = input.nextInt();
               if(z < 0 || z > defender.get(i).getShip(6))
                  System.out.println("Invalid number of submarines, nice try.");
               else
               {
                  defendersSubmergedThisTurn.add(new Fleet(0, 0, z, 0, defender.get(i).getController(), seaSite));
               }
            }
         }

         for(int i = 0; i < attacker.getShip(4)+attacker.getDamagedBattleships(); i++)
         {
            int roll = (int)(Math.random()*6+1);
            if(roll <= 4)
            {
               attackerHits++;
            }
         }
      
         for(int i = 0; i < attacker.getShip(5); i++)
         {
            int roll = (int)(Math.random()*6+1);
            if(roll <= 3)
            {
               attackerHits++;
            }
         }
      
         for(int i = 0; i < attacker.getShip(6) - numAttackSubmergedThisTurn; i++)
         {
            int roll = (int)(Math.random()*6+1);
            if(roll <= 2)
            {
               attackerHits++;
            }
         }
      
         for(int i = 0; i < defender.size(); i++)
         {
            for(int j = 0; j < defender.get(i).getShip(4)+defender.get(i).getDamagedBattleships(); i++)
            {
               int roll = (int)(Math.random()*6+1);
               if(roll <= 4)
               {
                  defenderHits++;
               }
            }
         
            for(int j = 0; j < defender.get(i).getShip(5); j++)
            {
               int roll = (int)(Math.random()*6+1);
               if(roll <= 3)
                  defenderHits++;
            }
            int defenderSubmerged = 0;
            for(int v = 0; v < defendersSubmergedThisTurn.size(); v++)
            {
               if(defender.get(i).getController().equals(defendersSubmergedThisTurn.get(v).getController()))
               {
                  defenderSubmerged += defendersSubmergedThisTurn.get(v).getShip(6);
                  break;
               }
            }
            for(int j = 0; j < defender.get(i).getShip(6) - defenderSubmerged; i++)
            {
               int roll = (int)(Math.random()*6+1);
               if(roll <= 2)
                  defenderHits++;
            }
         }
         while(defenderHits > 0)
         {
            System.out.println("The attacker has hits to assign.");
            if(attacker.getShip(4) * 2 + attacker.getShip(5) + attacker.getShip(6) + attacker.getShip(7) - defenderHits <= 0)
            {
               attacker.addTroops(4, -defenderHits);
               attacker.addTroops(5, -defenderHits);
               attacker.addTroops(6, -defenderHits);
               attacker.addTroops(7, -defenderHits);
               System.out.println("The attacking fleet has been wiped out.");
               defenderHits = 0;
               numAttackSubmergedThisTurn = 0; // They were wiped as well in their round of vulnerability, so we set them to this so they aren't added to surviving submerged fleet.
            }
            else
            {
               System.out.println("Input 4 to damage/remove battleships, 5 to remove cruisers, and 6 to remove submarines, and 7 to remove damaged battleships,."); 
               int type = input.nextInt();
               System.out.println("How many of that ship would you like to remove?");
               int remove = input.nextInt();
               if(remove > attacker.getShip(type))
                  System.out.println("You cannot remove more ships than you have. Please try again.");
               else if(type == 6 && numAttackSubmergedThisTurn != 0) //In the case they wish to remove some mix of submarines that stayed up and submerged
               {
                  System.out.println("Would you like to remove submarines about to submerge or submarines that stayed up? Press 1 to remove submarines staying up and 2 to remove submarines about to submerge");
                  type = input.nextInt();
                  System.out.println("How many of that type of submarine would you like to remove?");
                  remove = input.nextInt();

                  attacker.addTroops(6, -remove);
                  if(type == 2)
                  {
                     numAttackSubmergedThisTurn -= remove;
                  }
                  defenderHits -= remove;
               }
               else
               {
                  if(type == 4)
                     attacker.damageBattleships(remove);
                  else
                     attacker.addTroops(type, -remove);
                  defenderHits -= remove;
               }
            }
         }
      
         while(attackerHits > 0)
         {
            System.out.println("The defender(s) have hits to assign.");
            System.out.println("The following countries have defenders in the battle: ");
            for(int i = 0; i < defender.size(); i++)
            {
               System.out.println(defender.get(i).getController().getName());
            }
            System.out.println("What country's army would you like to assign some hits to?");
            String nombre = input.nextLine();
            for(int i = 0; i < defender.size(); i++)
            {
               if(nombre.equals(defender.get(i).getController().getName()))
               {
                  int defenderSubmerged = 0;
                  int l = -1;
                  for(int v = 0; v < defendersSubmergedThisTurn.size(); v++)
                  {
                     if(defender.get(i).getController().equals(defendersSubmergedThisTurn.get(v).getController()))
                     {
                        defenderSubmerged += defendersSubmergedThisTurn.get(v).getShip(6);
                        l = v;
                        break;
                     }
                  }

                  System.out.println("Input 4 to damage battleships, 5 to remove cruisers, and 6 to remove submarines."); 
                  int type = input.nextInt();
                  System.out.println("How many of that ship would you like to remove?");
                  int remove = input.nextInt();
                  if(remove > defender.get(i).getShip(type))
                     System.out.println("You cannot remove more ships than you have. Please try again.");
                  else if(type == 6 && defenderSubmerged != 0) //In the case they wish to remove some mix of submarines that stayed up and submerged
                  {
                     System.out.println("Would you like to remove submarines about to submerge or submarines that stayed up? Press 1 to remove submarines staying up and 2 to remove submarines about to submerge");
                     type = input.nextInt();
                     System.out.println("How many of that type of submarine would you like to remove?");
                     remove = input.nextInt();

                     defender.get(i).addTroops(6, -remove);
                     if(type == 2)
                     {  
                        defendersSubmergedThisTurn.get(l).addTroops(6, -remove);
                     }
                     attackerHits -= remove;
                  }
                  else
                  {
                     
                     attackerHits -= remove;
                     if(type == 4)
                        defender.get(i).damageBattleships(remove);
                     else
                        defender.get(i).addTroops(type, -remove);
                  }
                  break;
               }
            }
         }
         numAttackSubmergedPreviousTurns += numAttackSubmergedThisTurn;
         numAttackSubmergedThisTurn = 0;
         for(int i = 0; i < defendersSubmergedThisTurn.size(); i++)
         {
            for(int v = 0; v < defendersSubmergedPreviousTurns.size(); v++)
            {
               if(defendersSubmergedThisTurn.get(i).getController().equals(defendersSubmergedPreviousTurns.get(v).getController()))
               {
                  defendersSubmergedPreviousTurns.get(v).addTroops(6, defendersSubmergedThisTurn.get(i).getShip(6));
                  defendersSubmergedThisTurn.remove(i);
               }
            }
         }
         while(defendersSubmergedThisTurn.size() != 0)
         {
            defendersSubmergedPreviousTurns.add(defendersSubmergedThisTurn.get(0));
            defendersSubmergedThisTurn.remove(0);
         }

         System.out.println("The attacker may now decide whether to retreat or press the attack. Please enter 0 to retreat; any other value will press the attack");
         int t = input.nextInt();
         if(t==0)
         {
            seaSite.addTroops(current, 6, numAttackSubmergedPreviousTurns);
            for(int i = 0; i < defendersSubmergedPreviousTurns.size(); i++)
            {
               seaSite.addTroops(defendersSubmergedPreviousTurns.get(i).getController(), 6, defendersSubmergedPreviousTurns.get(i).getShip(6));
            }
            return true;
         }
         else if(defender.size() == 0 || attackerFleetSize <= 0)
         {
            attacker.addTroops(6, numAttackSubmergedPreviousTurns);
            for(int i = 0; i < defendersSubmergedPreviousTurns.size(); i++)
            {
               seaSite.addTroops(defendersSubmergedPreviousTurns.get(i).getController(), 6, defendersSubmergedPreviousTurns.get(i).getShip(6));
            }
            return false;
         }
      }
      return false;
   }
}