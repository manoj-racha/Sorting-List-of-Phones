package org.example;

import java.util.*;

class PhoneManager{
    private List<Phone> list = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    // Programmatic add (used by non-interactive callers)
    public void addPhone(Phone p) {
        list.add(p);
        System.out.println("Phone Added: " + p.getName());
    }


    public boolean removePhoneById(int id) {
        Iterator<Phone> it = list.iterator();
        while(it.hasNext()){
            Phone p = it.next();
            if(p.getId() == id){
                it.remove();
                System.out.println("Phone removed: id=" + id);
                return true;
            }
        }
        System.out.println("Phone not found: id=" + id);
        return false;
    }

    void sortPhonesByName(){
//        class NameComparator implements Comparator<Phone>{
//            public int compare(Phone o1, Phone o2){
//                return o1.getName().compareTo(o2.getName());
//            }
//        }
        Collections.sort(list,(Phone o1, Phone o2)->
                o1.getName().compareTo(o2.getName())
        );;
    }

    void sortPhonesByCost(){
//        class CostComparator implements Comparator<Phone> {
//            public int compare(Phone o1, Phone o2) {
//                return Double.compare(o1.getCost(), o2.getCost());
//            }
//        }

//        Collections.sort(list, new Comparator<Phone>() {)
//            public int compare(Phone o1, Phone o2) {
//                return Double.compare(o1.getCost(), o2.getCost());
//            }
//        });
        Collections.sort(list, (o1, o2) -> Double.compare(o1.getCost(), o2.getCost()));
        System.out.println("Sorted by cost");
    }

    void sortPhonesByCostDesc(){
//        class CostDescComparator implements Comparator<Phone>{
//            public int compare(Phone ob1, Phone ob2){
//                return Double.compare(ob2.getCost(), ob1.getCost());
//            }
//        }

        Collections.sort(list,new Comparator<Phone>(){
            public int compare(Phone ob1, Phone ob2){
                return Double.compare(ob2.getCost(), ob1.getCost());
            }
        });

        Collections.sort(list, (Phone ob1, Phone ob2) ->
                Double.compare(ob2.getCost(), ob1.getCost()));
    }



    void sortdob(){
        class DobComparator implements Comparator<Phone>{
            public int compare(Phone o1, Phone o2){
                String[] date1 = o1.getDob().split("-");
                String[] date2 = o2.getDob().split("-");

                int d1 = Integer.parseInt(date1[0]);
                int m1 = Integer.parseInt(date1[1]);
                int y1 = Integer.parseInt(date1[2]);

                int d2 = Integer.parseInt(date2[0]);
                int m2 = Integer.parseInt(date2[1]);
                int y2 = Integer.parseInt(date2[2]);

                if(y1 != y2){
                    return Integer.compare(y1,y2);
                }else if(m1 != m2){
                    return Integer.compare(m1,m2);
                }else {
                    return Integer.compare(d1, d2);
                }
            }
        }

        Collections.sort(list,new DobComparator());
    }

    void displayPhones(){
        for(Phone it:list){
            System.out.println(it.getId()+" "+it.getName()+" "+it.getBrand()+" "+it.getCost()+" "+it.getCamPix()+" "+it.getDob());
        }
    }




    Map<Integer,Phone> mpp = new HashMap<>();
    public void addPhoneMap(Phone p){
        mpp.put(p.getId(),p);
        System.out.println();
        System.out.println("Phone added to map");
    }

    public void removePhoneMap(int id){
        mpp.remove(id);
        System.out.println("Phone removed from map");
    }


}
