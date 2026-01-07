package Review;

@SpringBootApplication
public class SpringSecurity {

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityApplication.class, args);
	}

}

@Configuration
@EnableWebSecurity
public class MyConfig extends WebSecurityConfigurerAdapter{

//No operation Password Encoder 
//@Bean
//public PasswordEncoder pass() {
//	return 
//			NoOpPasswordEncoder.getInstance(); }
		
//public void configure(AuthenticationManagerBuilder e) throws Exception {
//	e.inMemoryAuthentication().withUser("customer").password("customer@123").roles("customer") }
		//Encryption
//	@Bean
//	public PasswordEncoder pass() {
//	return new BCryptPasswordEncoder(12); }
//	public void configure(AuthenticationManagerBuilder e) throws Exception {
//	e.inMemoryAuthentication().withUser("admin").password("$2a$12$qI87pAYwc2JrDVVmnEskaOzdmmBEWzUSh5WbnyLGR8cs09TO1tO1a").roles("admin"); }

	//Multiple Users
	@Bean
	public PasswordEncoder pass() {
	return new BCryptPasswordEncoder(12); }
	public void configure(AuthenticationManagerBuilder e) throws Exception {
	e.inMemoryAuthentication().withUser("manager").password("$2a$12$.fSS2IIv2zfHz9OhqzWaiuRPUokH/GFjVwKSOTy2uoMTeAb0412T2").roles("manager").and().withUser("admin").password("$2a$12$qI87pAYwc2JrDVVmnEskaOzdmmBEWzUSh5WbnyLGR8cs09TO1tO1a").roles("admin"); }

	public void configure(HttpSecurity e) throws Exception {
		e.authorizeRequests().antMatchers("/manager").hasRole("manager");
		e.authorizeRequests().antMatchers("/admin").hasAnyRole("manager","admin");
		e.authorizeRequests().antMatchers("/customer").permitAll().and().formLogin();
	}
}
@RestController
public class SecurityController {
	@GetMapping(value="/value")
	public String getvalue() {
		return "I am the user";
	}
	@GetMapping(value="/customer")
	public String getCustomer() {
		return "I am the Customer";
	}
	@GetMapping(value="/admin")
	public String getAdmin() {
		return "I am the Admin";
	}
	@GetMapping(value="/manager")
	public String getManager() {
		return "I am the Manager";
	}
}

