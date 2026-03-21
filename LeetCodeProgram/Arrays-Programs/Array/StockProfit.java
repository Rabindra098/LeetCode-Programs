package Array;

public class StockProfit {
	public static void main(String[] args) {
		int [] prices= {2,3,5,2,4,6};
		System.out.println(maxProfit(prices));
	}
	public static int maxProfit(int [] prices) {
		int minPrice=Integer.MAX_VALUE;
		int maxProfit=0;
		for(int price : prices) {
			if(price<minPrice)
				minPrice=price;
			else if(price-minPrice>maxProfit)
				maxProfit=price-minPrice;
		}
		return maxProfit;
	}
}
