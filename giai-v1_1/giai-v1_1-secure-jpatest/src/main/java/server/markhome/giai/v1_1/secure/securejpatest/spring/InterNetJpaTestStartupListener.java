
// Description: Spring StartupListener for the JpaTest program

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
 *	
 */

package server.markhome.giai.v1_1.secure.securejpatest.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Qualifier;
import java.util.concurrent.atomic.*;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.secure.jpa.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internet.jpa.*;

@Component
public class InterNetJpaTestStartupListener implements ApplicationContextAware {
    @Autowired
    // @Qualifier("TestSecure")
    private SecureJpaTestTestSchema testSecure;

    @Autowired
    // @Qualifier("TestInterNet")
    private InterNetJpaTestTestSchema testInterNet;


	static final AtomicReference<ApplicationContext> arApplicationContext = new AtomicReference<>(null);

	@Override
	public void setApplicationContext(final ApplicationContext applicationContext) throws BeansException {
		arApplicationContext.compareAndSet(arApplicationContext.get(), applicationContext);
	}

	public static ApplicationContext getApplicationContext() {
		return( arApplicationContext.get() );
	}


	@Autowired
	@Qualifier("secure11JpaHooksSchema")
	private SecureJpaHooksSchema secureJpaHooksSchema;

	@Autowired
	@Qualifier("internet11JpaHooksSchema")
	private InterNetJpaHooksSchema internetJpaHooksSchema;

	@EventListener
    public void onApplicationReady(ApplicationReadyEvent event) {
        System.err.println("InterNetJpaTest StartupListener tests beginning...");

		ISecureSchema.getBackingSecure().setApplicationContext(getApplicationContext());
		IInterNetSchema.getBackingInterNet().setApplicationContext(getApplicationContext());

		((SecureJpaSchema)ISecureSchema.getBackingSecure()).setJpaHooksSchema(secureJpaHooksSchema);
		((InterNetJpaSchema)IInterNetSchema.getBackingInterNet()).setJpaHooksSchema(internetJpaHooksSchema);


		ISecureSchema.getBackingSecure().wireTableTableInstances();
		IInterNetSchema.getBackingInterNet().wireTableTableInstances();
		ISecureSchema.setSecurityControl(new SecureJpaSecurityCache());

		IInterNetSchema.getBackingInterNet().bootstrapSchema(IInterNetSchema.getConsolidatedTableData());

        System.err.println("Executing testSecure.performTests()");
        try {
            String response = testSecure.performTests(null);
            if (response != null) {
                System.err.println("SecureJpaTestTestSchema.performTests() responded: " + response);
            }
            else {
                System.err.println("SecureJpaTestTestSchema.performTests() did not return a response");
            }
        }
        catch (Throwable th) {
            System.err.println("testSecure.performTests() threw " + th.getClass().getCanonicalName() + " - " + th.getMessage());
            th.printStackTrace(System.err);
        }

        System.err.println("Executing testInterNet.performTests()");
        try {
            String response = testInterNet.performTests(null);
            if (response != null) {
                System.err.println("InterNetJpaTestTestSchema.performTests() responded: " + response);
            }
            else {
                System.err.println("InterNetJpaTestTestSchema.performTests() did not return a response");
            }
        }
        catch (Throwable th) {
            System.err.println("testInterNet.performTests() threw " + th.getClass().getCanonicalName() + " - " + th.getMessage());
            th.printStackTrace(System.err);
        }

        System.err.println("InterNetJpaTest StartupListener tests complete.");
    }
}
