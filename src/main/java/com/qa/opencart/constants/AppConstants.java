package com.qa.opencart.constants;

import java.util.List;

public class AppConstants {
	
	public static final int DEFAULT_SHORT_WAIT= 5;
	public static final int DEFAULT_MEDIUM_WAIT= 10;
	public static final int DEFAULT_LARGE_WAIT= 15;
	
	public static final String LOGIN_PAGE_TITLE= "Account Login 11";
	public static final String LOGIN_PAGE_URL= "route=account/login";
	
	public static final String ACCOUNTS_PAGE_TITLE= "My Account";
	public static final String ACCOUNTS_PAGE_URL= "route=account/account";
	public static final int ACCOUNTS_PAGE_HEADER_COUNT= 4;
	public static final List<String> EXPECTED_ACCOUNTS_PAGE_HEADER_LISTS= List.of("My Account","My Orders","My Affiliate Account","Newsletter");

}
