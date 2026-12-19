/*
 *	MSS Code Factory CFBam 2.13 Business Application Model
 *
 *	Copyright 2020-2026 Mark Stephen Sobkow
 *
 *		This file is part of MSS Code Factory.
 *
 *		MSS Code Factory is available under dual commercial license from Mark Stephen
 *		Sobkow, or under the terms of the GNU General Public License, Version 3 or later.
 *
 *	    MSS Code Factory is free software: you can redistribute it and/or modify
 *	    it under the terms of the GNU General Public License as published by
 *	    the Free Software Foundation, either version 3 of the License, or
 *	    (at your option) any later version.
 *
 *		As a special exception, Mark Sobkow gives you permission to link this library
 *		with independent modules to produce an executable, provided that none of them
 *		conflict with the intent of the GPLv3; that is, you are not allowed to invoke
 *		the methods of this library from non-GPLv3-compatibly licensed code. You may not
 *		implement an LPGLv3 "wedge" to try to bypass this restriction. That said, code which
 *		does not rely on this library is free to specify whatever license its authors decide
 *		to use. Mark Sobkow specifically rejects the infectious nature of the GPLv3, and
 *		considers the mere act of including GPLv3 modules in an executable to be perfectly
 *		reasonable given tools like modern Java's single-jar deployment options.
 *
 *	    MSS Code Factory is distributed in the hope that it will be useful,
 *	    but WITHOUT ANY WARRANTY; without even the implied warranty of
 *	    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *	    GNU General Public License for more details.
 *
 *	    You should have received a copy of the GNU General Public License
 *	    along with MSS Code Factory.  If not, see <https://www.gnu.org/licenses/>.
 *
 *	Donations to support MSS Code Factory can be made at
 *	https://www.paypal.com/paypalme/MarkSobkow
 *
 *	Please contact Mark Stephen Sobkow at mark.sobkow@gmail.com for commercial licensing.
 */

 *	MSS Code Factory CFBam 2.13 Business Application Model
 */
public void addModelPath( String dirname )
{
	final String S_ProcName = "MSSBamCFPrefs.addModelPath() ";

	if( ( dirname == null ) || ( dirname.length() == 0 ) ) {
    	throw new RuntimeException( S_ProcName + "dirname is null or empty");
    }

    MSSBamCFPathDirInfo pathdir = new MSSBamCFPathDirInfo( dirname, null );
	ModelPath.add( pathdir.getPathName() );

    String propName;
    int seq = ModelPath.size() - 1;
   	if( seq > 0 ) {
		propName = new String( PROPNAME_MODELDIR + Integer.toString( seq ) );
        UPref.put( propName, pathdir.getPathName() );
    }
    else {
		propName = new String( PROPNAME_MODELDIR );
        UPref.put( propName, pathdir.getPathName() );
    }
}

/**
 *	Get an iteration of the cartridge path directories.
 *
 *	@return Iteration of String directory names.
 */
public Iterator<String> getModelPathIterator()
{
	int len = ModelPath.size();
	ArrayList<String> list = ( len > 0 ) ? new ArrayList<String>( len ) : new ArrayList<String>();
	for( int idx = 0; idx < len; idx ++ ) {
		String pathdir = ModelPath.get( idx );
		list.add( pathdir );
	}
	return( list.iterator() );
}

/**
 *	Add an XML rule cartridge directory the cartridge path.
 */
public void addCartridgePath( String dirname )
{
	final String S_ProcName = "MSSBamCFPrefs.addCartridgePath() ";
	if( ( dirname == null ) || ( dirname.length() == 0 ) ) {
    	throw new RuntimeException( S_ProcName + "Argument 1 dirname is null or empty");
    }

	String pathname = new String( dirname );
	CartridgePath.add( pathname );

    String propName;
    int seq = CartridgePath.size() - 1;
   	if( seq > 0 ) {
		propName = new String( PROPNAME_CARTRIDGEDIR + Integer.toString( seq ) );
        UPref.put( propName, pathname );
    }
    else {
		propName = new String( PROPNAME_CARTRIDGEDIR );
        UPref.put( propName, pathname );
    }
}

/**
 *	Get an iteration of the cartridge path directories.
 *
 *	@return Iteration of Strings.
 */
public Iterator<String> getCartridgePathIterator()
{
	Iterator<String> iter = CartridgePath.iterator();
	return( iter );
}

/**
 *	Default values are set for the user properties if no file
 *	is found.
 */
public synchronized void reset( ICFLibMessageLog log )
{

//	We need the user name and the home directory to set up a user's defaults

	String userName = getUserName( log );
	File homeDir = getHomeDir( log );

//	If we can't get the user name or home directory the defaults are null

	if( ( homeDir == null )
	 || ( userName == null ) || ( userName.length() == 0 ) )
	{
		RootGenDir = null;
        ModelPath.clear();
        CartridgePath.clear();
		return;
	}

//	Set the default development directory

	String msisaDir = new String( homeDir.getPath() + File.separator + "msscf" + File.separator );

//	Set the root generation directory

	setRootGenDir( msisaDir );

//	Set the application models and pacakges

	addModelPath( msisaDir + "/net-sourceforge-MssCF-2-11/java/model-2.13" );

//	Set the rule directories and packages

	addCartridgePath( msisaDir + "/net-sourceforge-MssCF-2-11/java/cartridge-2.13" );
}

/**
 *	Parse the properties into user preference values.
 */
protected void parseProperties(
	ICFLibMessageLog		log,
    boolean						reload )
{
	int							i;
    String						pathDir;
	String						prop;
	String						propName;
	MSSBamCFPathDirInfo			pathInfo;

    ModelPath.clear();
   	CartridgePath.clear();

//	Try to load the user's display preferences

//	DisplayOptions.reset();
//	DisplayOptions.mergeProperties( UPref, PROPBASE_OMFDISPLAY );

//	Get the root generation directory from the properties

	prop = UPref.getProperty( PROPNAME_ROOTGENDIR );
    if( prop != null ) {
    	RootGenDir = new String( prop );
    }

//	LOOP each model path property

	for( i = 0; i >= 0; i++ ) {

//		Try to get the model directory

    	if( i > 0 ) {
			propName = new String( PROPNAME_MODELDIR + Integer.toString( i ) );
        }
        else {
        	propName = PROPNAME_MODELDIR;
        }

        pathDir = UPref.getProperty( propName );

//		Allow for null package implying a jar file when adding the path entry

		if( ( pathDir != null ) && ( pathDir.length() > 0 ) )
        {
			ModelPath.add( new String( pathDir ) );
        }
        else {
        	break;
        }
    }

//	LOOP each cartridge path property

	for( i = 0; i >= 0; i++ ) {

//		Try to get the cartridge directory

    	if( i > 0 ) {
			propName = new String( PROPNAME_CARTRIDGEDIR + Integer.toString( i ) );
        }
        else {
        	propName = PROPNAME_CARTRIDGEDIR;
        }

        pathDir = UPref.getProperty( propName );

//		Allow for null package implying a jar file when adding the path entry

		if( ( pathDir != null ) && ( pathDir.length() > 0 ) ) {
			CartridgePath.add( new String( pathDir ) );
        }
        else {
        	break;
        }
    }
}

/**
 *	Save the user preferences file.
 */
public boolean savePreferences( ICFLibMessageLog log )
{
	final String S_ProcName = "MSSBamCFPrefs.savePreferences() ";
	boolean retStatus = false;

//	Push the user's display properties to the user preferences

//	DisplayOptions.putProperties( UPref, PROPBASE_OMFDISPLAY );

//	Create the file handle if necessary

	if( UPrefFile == null ) {
		UPrefFile = new File( UPrefFileName );
    }

//	Make sure existing files have valid permissions

	if( UPrefFile.exists() ) {
		if( ! UPrefFile.isFile() ) {
			UPrefFile = null;
			log.message( UPrefFile.getPath() + "is not a file." );
			return( false );
		}

		if( ! UPrefFile.canRead() ) {
			UPrefFile = null;
			log.message( "User preferences file " + UPrefFileName + " is not readable" );
			return( false );
		}

		if( ! UPrefFile.canWrite() ) {
			UPrefFile = null;
			log.message( "User preferences file " + UPrefFileName + " is not writable" );
			return( false );
		}
	}

//	Open the file for writing

    FileOutputStream fileWriter = null;
	try {
		fileWriter = new FileOutputStream( UPrefFileName );
		if( fileWriter == null ) {
			UPrefFile = null;
			log.message( "Could not write user preferences file " + UPrefFileName );
			return( false );
		}
    }
	catch ( IOException e ) {
		UPrefFile = null;
		throw new RuntimeException( S_ProcName + "Could not write user preferences file "
        	+ UPrefFileName
    		+ ": "
			+ e.getMessage() );
    }

//	Save the properties to the file

	try {
		UPref.store( fileWriter,
        	"MSSBamCF Preferences for " + getUserName( null ) );

		fileWriter.flush();
		fileWriter.close();

    	retStatus = true;

		log.message( "Saved user preferences file " + UPrefFileName );
	}
	catch ( IOException e ) {
		UPrefFile = null;
		log.message( "Error creating default user preferences file: "
              	+ e.getMessage() );
	}

	return( retStatus );
}

/**
 *	Load the user preferences from their home directory.
 *	<p>
 *	If there is no existing preferences file, defaults are
 *	set and the file is created.
 *
 *	@param	reload	If set the preferences are always reread or reset.
 *	@return	True if preferences were properly loaded, false if errors occured.
 */
public boolean loadPreferences( ICFLibMessageLog log, boolean reload )
//throws IOException
{
	final String S_ProcName = "MSSBamCFPrefs.loadPreferences() ";
	if( ( UPref != null ) && ( ! reload ) ) {
		return( true );
	}

//    DisplayOptions.reset();
    ModelPath.clear();

	UPref = new Properties();

	log.message( "Loading user preferences..." );
	log.indent();

	File homeDir = getHomeDir( log );
	if( homeDir == null ) {
		log.dedent();
		return( false );
	}

	if( ( UPrefFileName == null ) || reload ) {
		UPrefFileName = new String( homeDir.getPath() + File.separator + FILENAME_MSSCFRC );
		UPrefFile = new File( UPrefFileName );
    	reset( log );
	}

    if( ! UPrefFile.exists() ) {
		return( savePreferences( log ) );
	}

//	Verify that we have a valid user preferences file

	if( ! UPrefFile.isFile() ) {
		UPrefFile = null;
		log.message( UPrefFile.getPath() + "is not a file." );
		log.dedent();
		return( false );
	}

	if( ! UPrefFile.canRead() ) {
		UPrefFile = null;
		log.message( "Permission denied attempting to read file " + UPrefFileName );
		log.dedent();
		return( false );
	}

//	Open the user preferences file for reading

    FileInputStream fileReader = null;
	try {
		fileReader = new FileInputStream( UPrefFileName );
		if( fileReader == null ) {
			UPrefFile = null;
			log.message( "Could not load user preferences file " + UPrefFileName );
			log.dedent();
			return( false );
		}
	}
    catch ( IOException e ) {
		UPrefFile = null;
		throw new RuntimeException( S_ProcName + "Could not read user preferences file "
			+ UPrefFileName
            + ": "
            + e.getMessage() );
    }

//	Load the user preferences from the file

	try {
		log.message( "Loading user preferences from " + UPrefFileName );
		UPref.load( fileReader );
	}
	catch( IOException e ) {
		UPrefFile = null;
		log.message( "Error reading preferences file " + UPrefFileName + ": "
				+ e.getMessage() );
	}

//	Close the user preferences

	try {
		fileReader.close();
	}
	catch ( IOException e ) {
		UPrefFile = null;
	}

//	Parse the properties

	parseProperties( log, reload );

//	Now that we've read the user preferences file we assume it will remain valid.

	log.dedent();
    return( true );
}

}
