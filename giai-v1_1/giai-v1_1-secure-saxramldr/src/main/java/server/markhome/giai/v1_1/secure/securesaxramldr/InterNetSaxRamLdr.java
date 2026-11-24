// Description: Java 25 XML SAX Parser for InterNet.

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

package server.markhome.giai.v1_1.secure.securesaxramldr;

import org.apache.log4j.*;
import server.markhome.cf.*;
import server.markhome.cf.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;

import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.secure.InterNetRam.*;
import server.markhome.giai.v1_1.secure.InterNetSaxLoader.*;

public class InterNetSaxRamLdr
	extends InterNetSaxLdr
{
	private static ICFLibMessageLog log = IYCFConsoleMessageLog.getService().getInstance();

	// Constructors

	public InterNetSaxRamLdr() {
		super( log );
	}

	// main() entry point

	public static void main( String args[] ) {
		final String S_ProcName = "InterNetSaxRamLdr.main() ";
		initConsoleLog();
		int numArgs = args.length;
		if( numArgs >= 2 ) {
			IInterNetSchema interNetSchema = new InterNetRamSchema();
			IInterNetSchemaObj interNetSchemaObj = new InterNetSchemaObj();
			interNetSchemaObj.setBackingStore( interNetSchema );
			InterNetSaxLdr cli = new InterNetSaxRamLdr();
			InterNetSaxLoader loader = cli.getSaxLoader();
			loader.setSchemaObj( interNetSchemaObj );
			String url = args[1];
			try {
				interNetSchema.connect( "system", "system", "system", "system" );
				interNetSchema.rollback();
				interNetSchema.beginTransaction();
				interNetSchemaObj.setSecCluster( interNetSchemaObj.getClusterTableObj().getSystemCluster() );
				interNetSchemaObj.setSecTenant( interNetSchemaObj.getTenantTableObj().getSystemTenant() );
				interNetSchemaObj.setSecSession( interNetSchemaObj.getSecSessionTableObj().getSystemSession() );
				SecureAuthorization auth = new SecureAuthorization();
				auth.setSecCluster( interNetSchemaObj.getSecCluster() );
				auth.setSecTenant( interNetSchemaObj.getSecTenant() );
				auth.setSecSession( interNetSchemaObj.getSecSession() );
				interNetSchemaObj.setAuthorization( auth );
				loader.setUseCluster( interNetSchemaObj.getSecCluster() );
				loader.setUseTenant( interNetSchemaObj.getSecTenant() );
				applyLoaderOptions( loader, args[0] );
				cli.evaluateRemainingArgs( args, 2 );
				loader.parseFile( url );
				interNetSchema.commit();
				interNetSchema.disconnect( true );
			}
			catch( Exception e ) {
				log.message( S_ProcName + "EXCEPTION: Could not parse XML file \"" + url + "\": " + e.getMessage() );
				e.printStackTrace( System.out );
			}
			catch( Error e ) {
				log.message( S_ProcName + "ERROR: Could not parse XML file \"" + url + "\": " + e.getMessage() );
				e.printStackTrace( System.out );
			}
			finally {
				if( interNetSchema.isConnected() ) {
					interNetSchema.rollback();
					interNetSchema.disconnect( false );
				}
			}
		}
		else {
			log.message( S_ProcName + "ERROR: Expected at least two argument specifying the loader options and the name of the XML file to parse.  The first argument may be empty." );
		}
	}

	// Initialize the console log

	protected static void initConsoleLog() {
//		Layout layout = new PatternLayout(
//				"%d{ISO8601}"		// Start with a timestamp
//			+	" %-5p"				// Include the severity
//			+	" %C.%M"			// pkg.class.method()
//			+	" %F[%L]"			// File[lineNumber]
//			+	": %m\n" );			// Message text
//		BasicConfigurator.configure( new ConsoleAppender( layout, "System.out" ) );
	}

	// Evaluate remaining arguments

	public void evaluateRemainingArgs( String[] args, int consumed ) {
		// There are no extra arguments for the RAM "database" instance
		if( args.length > consumed ) {
			log.message( "InterNetSaxRamLdr.evaluateRemainingArgs() WARNING No extra arguments are expected for a RAM database instance, but "
				+ Integer.toString( args.length - consumed )
				+ " extra arguments were specified.  Extra arguments ignored." );
		}
	}

}
