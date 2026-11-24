
// Description: Java 25 Configuration of the JpaTest application

/*
 *	server.markhome.giai.Secure
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Secure - Security Services
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow mark.sobkow@gmail.com
 *	
 *	These files are part of Guided Intelligence Architecture Implementation Security Services.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Yorkton Code Fractal Security Services is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 *	or FITNESS FOR A PARTICULAR PURPOSE express or implied unless required by
 *	Canadian Software Standards or International Law or Treaties.
 *	
 *	See the License for the specific language governing permissions and limitations under
 *	the License.
 *	
 */

package server.markhome.giai.v1_1.secure.securejpatest.spring;

import java.util.Properties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secure.jpa.*;
import server.markhome.giai.v1_1.secure.securejpatest.SecureJpaTest;

@Configuration
public class SecureJpaTestConfiguration {
	
	@Bean(name = "appApplicationProperties")
	public Properties appApplicationProperties() {
		return( SecureJpaTest.getApplicationProperties() );
	}
	
	@Bean(name = "appSystemProperties")
	public Properties appSystemProperties() {
		return( SecureJpaTest.getSystemProperties() );
	}

	@Bean(name = "appUserDefaultProperties")
	public Properties appUserDefaultProperties() {
		return( SecureJpaTest.getUserDefaultProperties() );
	}
	
	@Bean(name = "appUserProperties")
	public Properties appUserProperties() {
		return( SecureJpaTest.getUserProperties() );
	}
	
	@Bean(name = "appMergedProperties")
	public Properties appMergedProperties() {
		return( SecureJpaTest.getMergedProperties() );
	}
}
