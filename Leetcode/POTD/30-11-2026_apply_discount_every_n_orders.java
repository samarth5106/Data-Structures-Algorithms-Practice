class Cashier {
    int n;
    int disc;
  //  int[] prdct;
   // int[] prices;
    int cnt=0;
    HashMap<Integer, Integer> mp=new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        disc=discount;
        int v=products.length;
        // prdct=new int[v];
        // prdct=products;
        // this.prices=new int[v];
        // this.prices=prices;
        for(int i=0;i<v;i++){
            mp.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        cnt++;
        int l=product.length;
        int subtotal=0;
        for(int i=0;i<l;i++){
            int id=product[i];
            int price=mp.get(id);
            subtotal+=amount[i]*(price);
        }
        double ans=subtotal;
        if(cnt==n){
            ans=subtotal*((100-disc)/100.0);
            cnt=0;
        }
        return ans;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
