import java.util.Scanner;
class ED215{
    static class Customer implements Comparable<Customer>{
        String name;
        int offer;
        Customer(String name, int offer){
            this.name=name;
            this.offer=offer;
        }
        public int compareTo(ED215.Customer b){return b.offer-this.offer;}
        public String toString(){return String.valueOf(offer) + " " + this.name;}
    }
    public static void main(String[] args) {
        StringBuilder sv = new StringBuilder();
        Scanner in = new Scanner(System.in);
        int nTimes=in.nextInt(); in.nextLine(); //skipEOL
        MinHeap<Customer> customers=new MinHeap<>(nTimes);
        for(int n=0; n<nTimes; n++){
            String typeEv=in.next();
            if(typeEv.equals("OFERTA")){
                customers.insert(new Customer(in.next(), in.nextInt()));
                in.nextLine(); //skipEOL
            }else{
                sv.append(customers.removeMin().toString() + "\n");
            }
        }
        System.out.print(sv.toString());
        in.close();
    }
}