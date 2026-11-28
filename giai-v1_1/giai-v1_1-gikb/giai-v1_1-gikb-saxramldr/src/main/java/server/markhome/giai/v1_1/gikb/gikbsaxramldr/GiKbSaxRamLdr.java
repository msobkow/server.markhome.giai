// Description: Java 25 XML SAX Parser for GiKb.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikbsaxramldr;

import org.apache.log4j.*;
import server.markhome.cf.*;
import server.markhome.cf.*;
import server.markhome.giai.v1_1.gikb.gikb.*;

import server.markhome.giai.v1_1.gikb.gikbobj.*;
import server.markhome.giai.v1_1.gikb.GiKbRam.*;
import server.markhome.giai.v1_1.gikb.GiKbSaxLoader.*;

public class GiKbSaxRamLdr
	extends GiKbSaxLdr
{
	private static ICFLibMessageLog log = IYCFConsoleMessageLog.getService().getInstance();

	// Constructors

	public GiKbSaxRamLdr() {
		super( log );
	}

	// main() entry point

	public static void main( String args[] ) {
		final String S_ProcName = "GiKbSaxRamLdr.main() ";
		initConsoleLog();
		int numArgs = args.length;
		if( numArgs >= 2 ) {
			IGiKbSchema giKbSchema = new GiKbRamSchema();
			IGiKbSchemaObj giKbSchemaObj = new GiKbSchemaObj();
			giKbSchemaObj.setBackingStore( giKbSchema );
			GiKbSaxLdr cli = new GiKbSaxRamLdr();
			GiKbSaxLoader loader = cli.getSaxLoader();
			loader.setSchemaObj( giKbSchemaObj );
			String url = args[1];
			try {
				giKbSchema.connect( "system", "system", "system", "system" );
				giKbSchema.rollback();
				giKbSchema.beginTransaction();
				giKbSchemaObj.setSecCluster( giKbSchemaObj.getClusterTableObj().getSystemCluster() );
				giKbSchemaObj.setSecTenant( giKbSchemaObj.getTenantTableObj().getSystemTenant() );
				giKbSchemaObj.setSecSession( giKbSchemaObj.getSecSessionTableObj().getSystemSession() );
				GiKbAuthorization auth = new GiKbAuthorization();
				auth.setSecCluster( giKbSchemaObj.getSecCluster() );
				auth.setSecTenant( giKbSchemaObj.getSecTenant() );
				auth.setSecSession( giKbSchemaObj.getSecSession() );
				giKbSchemaObj.setAuthorization( auth );
				loader.setUseCluster( giKbSchemaObj.getSecCluster() );
				loader.setUseTenant( giKbSchemaObj.getSecTenant() );
				applyLoaderOptions( loader, args[0] );
				cli.evaluateRemainingArgs( args, 2 );
				loader.parseFile( url );
				giKbSchema.commit();
				giKbSchema.disconnect( true );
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
				if( giKbSchema.isConnected() ) {
					giKbSchema.rollback();
					giKbSchema.disconnect( false );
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
			log.message( "GiKbSaxRamLdr.evaluateRemainingArgs() WARNING No extra arguments are expected for a RAM database instance, but "
				+ Integer.toString( args.length - consumed )
				+ " extra arguments were specified.  Extra arguments ignored." );
		}
	}

}
