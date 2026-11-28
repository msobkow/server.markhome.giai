// Description: Java 25 XML SAX Parser for BusModel.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.internet.internetsaxramldr;

import org.apache.log4j.*;
import server.markhome.cf.*;
import server.markhome.cf.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;

import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;
import server.markhome.giai.v1_1.internet.BusModelRam.*;
import server.markhome.giai.v1_1.internet.BusModelSaxLoader.*;

public class BusModelSaxRamLdr
	extends BusModelSaxLdr
{
	private static ICFLibMessageLog log = IYCFConsoleMessageLog.getService().getInstance();

	// Constructors

	public BusModelSaxRamLdr() {
		super( log );
	}

	// main() entry point

	public static void main( String args[] ) {
		final String S_ProcName = "BusModelSaxRamLdr.main() ";
		initConsoleLog();
		int numArgs = args.length;
		if( numArgs >= 2 ) {
			IBusModelSchema busModelSchema = new BusModelRamSchema();
			IBusModelSchemaObj busModelSchemaObj = new BusModelSchemaObj();
			busModelSchemaObj.setBackingStore( busModelSchema );
			BusModelSaxLdr cli = new BusModelSaxRamLdr();
			BusModelSaxLoader loader = cli.getSaxLoader();
			loader.setSchemaObj( busModelSchemaObj );
			String url = args[1];
			try {
				busModelSchema.connect( "system", "system", "system", "system" );
				busModelSchema.rollback();
				busModelSchema.beginTransaction();
				busModelSchemaObj.setSecCluster( busModelSchemaObj.getClusterTableObj().getSystemCluster() );
				busModelSchemaObj.setSecTenant( busModelSchemaObj.getTenantTableObj().getSystemTenant() );
				busModelSchemaObj.setSecSession( busModelSchemaObj.getSecSessionTableObj().getSystemSession() );
				SecureAuthorization auth = new SecureAuthorization();
				auth.setSecCluster( busModelSchemaObj.getSecCluster() );
				auth.setSecTenant( busModelSchemaObj.getSecTenant() );
				auth.setSecSession( busModelSchemaObj.getSecSession() );
				busModelSchemaObj.setAuthorization( auth );
				loader.setUseCluster( busModelSchemaObj.getSecCluster() );
				loader.setUseTenant( busModelSchemaObj.getSecTenant() );
				applyLoaderOptions( loader, args[0] );
				cli.evaluateRemainingArgs( args, 2 );
				loader.parseFile( url );
				busModelSchema.commit();
				busModelSchema.disconnect( true );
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
				if( busModelSchema.isConnected() ) {
					busModelSchema.rollback();
					busModelSchema.disconnect( false );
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
			log.message( "BusModelSaxRamLdr.evaluateRemainingArgs() WARNING No extra arguments are expected for a RAM database instance, but "
				+ Integer.toString( args.length - consumed )
				+ " extra arguments were specified.  Extra arguments ignored." );
		}
	}

}
