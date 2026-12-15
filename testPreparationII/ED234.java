import java.util.Scanner;
class ED234{
    static class Review{
        int total;
        int quantity;
        Review(int t, int q){
            total=t;
            quantity=q;
        }
        public float getAvgGrade(){return (float)total/quantity;}
    }
    public static void printPositive(BSTMapNode<String, Review> cur){
        if(cur==null){return;}
        printPositive(cur.getLeft());
        if(cur.getValue().getAvgGrade()>=5.0){System.out.println(cur.getKey());}
        printPositive(cur.getRight());
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int flag=in.nextInt();
        int nRegisters=in.nextInt(); in.nextLine();
        BSTMap<String, Review> reviews = new BSTMap<>();
        int maxQuant=0;
        String maxQuantName="";
        for(int i=0; i<nRegisters; i++){
            String key=in.next();
            int grade=in.nextInt();
            Review review=reviews.get(key);
            if(review!=null){
                if(review.quantity + 1>maxQuant){
                    maxQuant=review.quantity+1;
                    maxQuantName=key;
                }
                reviews.put(key, new Review(review.total + grade, review.quantity + 1));
            }else{
                reviews.put(key, new Review(grade, 1));
            }
        }
        if(flag==1){
            System.out.println(reviews.size());
        }
        if(flag==2){
            System.out.println(maxQuantName + " " + String.valueOf(maxQuant));
        }
        if(flag==3){
            printPositive(reviews.getRoot());
        }
        in.close();
    }
}