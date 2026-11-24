// Description: Java 25 edit object instance implementation for GiKb DefClass.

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

package server.markhome.giai.v1_1.gikb.gikbobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public class GiKbDefClassEditObj
	implements IGiKbDefClassEditObj
{
	protected IGiKbDefClassObj orig;
	protected IGiKbDefClass rec;
	protected IGiKbDefClassObj optionalParentBaseDefClass;

	public GiKbDefClassEditObj( IGiKbDefClassObj argOrig ) {
		orig = argOrig;
		getRec();
		IGiKbDefClass origRec = orig.getRec();
		rec.set( origRec );
		optionalParentBaseDefClass = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getDefClassTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "DefClass" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( null );
	}

	@Override
	public String getObjName() {
		String objName;
		objName = getRequiredName();
		return( objName );
	}

	@Override
	public ICFAnyObj getObjQualifier( Class qualifyingClass ) {
		ICFAnyObj container = this;
		if( qualifyingClass != null ) {
			while( container != null ) {
				if( container instanceof IGiKbClusterObj ) {
					break;
				}
				else if( container instanceof IGiKbTenantObj ) {
					break;
				}
				else if( qualifyingClass.isInstance( container ) ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		else {
			while( container != null ) {
				if( container instanceof IGiKbClusterObj ) {
					break;
				}
				else if( container instanceof IGiKbTenantObj ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		return( container );
	}

	@Override
	public ICFAnyObj getNamedObject( Class qualifyingClass, String objName ) {
		ICFAnyObj topContainer = getObjQualifier( qualifyingClass );
		if( topContainer == null ) {
			return( null );
		}
		ICFAnyObj namedObject = topContainer.getNamedObject( objName );
		return( namedObject );
	}

	@Override
	public ICFAnyObj getNamedObject( String objName ) {
		String nextName;
		String remainingName;
		ICFAnyObj subObj = null;
		ICFAnyObj retObj;
		int nextDot = objName.indexOf( '.' );
		if( nextDot >= 0 ) {
			nextName = objName.substring( 0, nextDot );
			remainingName = objName.substring( nextDot + 1 );
		}
		else {
			nextName = objName;
			remainingName = null;
		}
		if( remainingName == null ) {
			retObj = subObj;
		}
		else if( subObj == null ) {
			retObj = null;
		}
		else {
			retObj = subObj.getNamedObject( remainingName );
		}
		return( retObj );
	}

	@Override
	public String getObjQualifiedName() {
		String qualName = getObjName();
		ICFAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof IGiKbClusterObj ) {
				container = null;
			}
			else if( container instanceof IGiKbTenantObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				qualName = containerName + "." + qualName;
				container = container.getObjScope();
			}
		}
		return( qualName );
	}

	@Override
	public String getObjFullName() {
		String fullName = getObjName();
		ICFAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof IGiKbClusterObj ) {
				container = null;
			}
			else if( container instanceof IGiKbTenantObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				fullName = containerName + "." + fullName;
				container = container.getObjScope();
			}
		}
		return( fullName );
	}

	@Override
	public IGiKbDefClassObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IGiKbDefClassObj retobj = getSchema().getDefClassTableObj().realiseDefClass( (IGiKbDefClassObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsDefClass().forget();
	}

	@Override
	public IGiKbDefClassObj read() {
		IGiKbDefClassObj retval = getOrigAsDefClass().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbDefClassObj read( boolean forceRead ) {
		IGiKbDefClassObj retval = getOrigAsDefClass().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbDefClassObj create() {
		copyRecToOrig();
		IGiKbDefClassObj retobj = ((IGiKbSchemaObj)getOrigAsDefClass().getSchema()).getDefClassTableObj().createDefClass( getOrigAsDefClass() );
		if( retobj == getOrigAsDefClass() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbDefClassEditObj update() {
		getSchema().getDefClassTableObj().updateDefClass( (IGiKbDefClassObj)this );
		return( null );
	}

	@Override
	public GiKbDefClassEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getDefClassTableObj().deleteDefClass( getOrigAsDefClass() );
		return( null );
	}

	@Override
	public IGiKbDefClassTableObj getDefClassTable() {
		return( orig.getSchema().getDefClassTableObj() );
	}

	@Override
	public IGiKbDefClassEditObj getEdit() {
		return( (IGiKbDefClassEditObj)this );
	}

	@Override
	public IGiKbDefClassEditObj getEditAsDefClass() {
		return( (IGiKbDefClassEditObj)this );
	}

	@Override
	public IGiKbDefClassEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IGiKbDefClassObj getOrig() {
		return( orig );
	}

	@Override
	public IGiKbDefClassObj getOrigAsDefClass() {
		return( (IGiKbDefClassObj)orig );
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( orig.getSchema() );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		orig.setSchema(value);
	}

	@Override
	public IGiKbDefClass getRec() {
		if( rec == null ) {
			rec = getOrigAsDefClass().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryDefClass().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbDefClass value ) {
		if( rec != value ) {
			rec = value;
			optionalParentBaseDefClass = null;
		}
	}

	@Override
	public IGiKbDefClass getDefClassRec() {
		return( (IGiKbDefClass)getRec() );
	}

	@Override
	public $implCommaIJavaOptAtomType$ getPKey() {
		return( orig.getPKey() );
	}

	@Override
	public void setPKey( $implCommaIJavaOptAtomType$ value ) {
		orig.setPKey( value );
		copyPKeyToRec();
	}

	@Override
	public boolean getIsNew() {
		return( orig.getIsNew() );
	}

	@Override
	public void setIsNew( boolean value ) {
		orig.setIsNew( value );
	}

	@Override
	public short getRequiredId() {
		return( getPKey() );
	}

	@Override
	public void setRequiredId(short value) {
		if (getPKey() != value) {
			setPKey(value);
		}
	}

	@Override
	public String getRequiredName() {
		return( getDefClassRec().getRequiredName() );
	}

	@Override
	public void setRequiredName( String value ) {
		if( getDefClassRec().getRequiredName() != value ) {
			getDefClassRec().setRequiredName( value );
		}
	}

	@Override
	public Short getOptionalBaseId() {
		return( getDefClassRec().getOptionalBaseId() );
	}

	@Override
	public IGiKbDefClassObj getOptionalParentBaseDefClass() {
		return( getOptionalParentBaseDefClass( false ) );
	}

	@Override
	public IGiKbDefClassObj getOptionalParentBaseDefClass( boolean forceRead ) {
		if( forceRead || ( optionalParentBaseDefClass == null ) ) {
			boolean anyMissing = false;
			if( getDefClassRec().getOptionalBaseId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbDefClassObj obj = ((IGiKbSchemaObj)getOrigAsDefClass().getSchema()).getDefClassTableObj().readDefClassByIdIdx( getDefClassRec().getOptionalBaseId() );
				optionalParentBaseDefClass = obj;
			}
		}
		return( optionalParentBaseDefClass );
	}

	@Override
	public void setOptionalParentBaseDefClass( IGiKbDefClassObj value ) {
		if( rec == null ) {
			getDefClassRec();
		}
		if( value != null ) {
			optionalParentBaseDefClass = value;
			getDefClassRec().setOptionalParentBaseDefClass(value.getDefClassRec());
		}
		else {
			optionalParentBaseDefClass = null;
			getDefClassRec().setOptionalParentBaseDefClass((IGiKbDefClass)null);
		}
		optionalParentBaseDefClass = value;
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			if (getPKey() != rec.getPKey()) {
				rec.setPKey(getPKey());
			}
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			if (getPKey() != rec.getPKey()) {
				setPKey(rec.getPKey());
			}
		}
	}

	@Override
	public void copyRecToOrig() {
		IGiKbDefClass origRec = getOrigAsDefClass().getDefClassRec();
		IGiKbDefClass myRec = getDefClassRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbDefClass origRec = getOrigAsDefClass().getDefClassRec();
		IGiKbDefClass myRec = getDefClassRec();
		myRec.set( origRec );
	}
}
