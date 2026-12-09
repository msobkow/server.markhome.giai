
// Description: Spring StartupListener for the JpaTest program

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.busmodel.busmodeljpatest.spring;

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
import server.markhome.giai.v1_1.fractal.gikbpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.fractal.gikbpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.fractal.gikb.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secure.jpa.*;
import server.markhome.giai.v1_1.internet.internet.jpa.*;
import server.markhome.giai.v1_1.fractal.gikb.jpa.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.fractal.gikbpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodel.jpa.*;

@Component
public class BusModelJpaTestStartupListener implements ApplicationContextAware {
    @Autowired
    // @Qualifier("TestSecure")
    private SecureJpaTestTestSchema testSecure;

    @Autowired
    // @Qualifier("TestInterNet")
    private InterNetJpaTestTestSchema testInterNet;

    @Autowired
    // @Qualifier("TestGiKb")
    private GiKbJpaTestTestSchema testGiKb;

    @Autowired
    // @Qualifier("TestBusModel")
    private BusModelJpaTestTestSchema testBusModel;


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

	@Autowired
	@Qualifier("gikb11JpaHooksSchema")
	private GiKbJpaHooksSchema gikbJpaHooksSchema;

	@Autowired
	@Qualifier("busmodel11JpaHooksSchema")
	private BusModelJpaHooksSchema busmodelJpaHooksSchema;

	@EventListener
    public void onApplicationReady(ApplicationReadyEvent event) {
        System.err.println("BusModelJpaTest StartupListener tests beginning...");

		ISecureSchema.getBackingSecure().setApplicationContext(getApplicationContext());
		IInterNetSchema.getBackingInterNet().setApplicationContext(getApplicationContext());
		IGiKbSchema.getBackingGiKb().setApplicationContext(getApplicationContext());
		IBusModelSchema.getBackingBusModel().setApplicationContext(getApplicationContext());

		((SecureJpaSchema)ISecureSchema.getBackingSecure()).setJpaHooksSchema(secureJpaHooksSchema);
		((InterNetJpaSchema)IInterNetSchema.getBackingInterNet()).setJpaHooksSchema(internetJpaHooksSchema);
		((GiKbJpaSchema)IGiKbSchema.getBackingGiKb()).setJpaHooksSchema(gikbJpaHooksSchema);
		((BusModelJpaSchema)IBusModelSchema.getBackingBusModel()).setJpaHooksSchema(busmodelJpaHooksSchema);


		ISecureSchema.getBackingSecure().wireTableTableInstances();
		IInterNetSchema.getBackingInterNet().wireTableTableInstances();
		IGiKbSchema.getBackingGiKb().wireTableTableInstances();
		IBusModelSchema.getBackingBusModel().wireTableTableInstances();
		ISecureSchema.setSecurityControl(new SecureJpaSecurityCache());

		IBusModelSchema.getBackingBusModel().bootstrapSchema(IBusModelSchema.getConsolidatedTableData());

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

        System.err.println("Executing testGiKb.performTests()");
        try {
            String response = testGiKb.performTests(null);
            if (response != null) {
                System.err.println("GiKbJpaTestTestSchema.performTests() responded: " + response);
            }
            else {
                System.err.println("GiKbJpaTestTestSchema.performTests() did not return a response");
            }
        }
        catch (Throwable th) {
            System.err.println("testGiKb.performTests() threw " + th.getClass().getCanonicalName() + " - " + th.getMessage());
            th.printStackTrace(System.err);
        }

        System.err.println("Executing testBusModel.performTests()");
        try {
            String response = testBusModel.performTests(null);
            if (response != null) {
                System.err.println("BusModelJpaTestTestSchema.performTests() responded: " + response);
            }
            else {
                System.err.println("BusModelJpaTestTestSchema.performTests() did not return a response");
            }
        }
        catch (Throwable th) {
            System.err.println("testBusModel.performTests() threw " + th.getClass().getCanonicalName() + " - " + th.getMessage());
            th.printStackTrace(System.err);
        }

        System.err.println("BusModelJpaTest StartupListener tests complete.");
    }
}
