// Description: Java 25 base object instance implementation for DefClass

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

public class GiKbDefClassObj
	implements IGiKbDefClassObj
{
	protected boolean isNew;
	protected IGiKbDefClassEditObj edit;
	protected IGiKbSchemaObj schema;
	protected $implCommaIJavaOptAtomType$ pKey;
	protected IGiKbDefClass rec;
	protected IGiKbDefClassObj optionalParentBaseDefClass;

	public GiKbDefClassObj() {
		isNew = true;
		optionalParentBaseDefClass = null;
	}

	public GiKbDefClassObj( IGiKbSchemaObj argSchema ) {
		schema = argSchema;
		isNew = true;
		edit = null;
		optionalParentBaseDefClass = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getDefClassTableObj().getClassCode() );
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
		IGiKbDefClassObj retobj = ((IGiKbSchemaObj)getSchema()).getDefClassTableObj().realiseDefClass(
			(IGiKbDefClassObj)this );
		return( (IGiKbDefClassObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getDefClassTableObj().reallyDeepDisposeDefClass( (IGiKbDefClassObj)this );
	}

	@Override
	public IGiKbDefClassObj read() {
		IGiKbDefClassObj retobj = ((IGiKbSchemaObj)getSchema()).getDefClassTableObj().readDefClassByIdIdx( getPKey(), false );
		return( (IGiKbDefClassObj)retobj );
	}

	@Override
	public IGiKbDefClassObj read( boolean forceRead ) {
		IGiKbDefClassObj retobj = ((IGiKbSchemaObj)getSchema()).getDefClassTableObj().readDefClassByIdIdx( getPKey(), forceRead );
		return( (IGiKbDefClassObj)retobj );
	}

	@Override
	public IGiKbDefClassTableObj getDefClassTable() {
		return( ((IGiKbSchemaObj)getSchema()).getDefClassTableObj() );
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		schema = value;
	}

	@Override
	public IGiKbDefClass getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryDefClass().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableDefClass().readDerivedByIdIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
						getPKey() );
				if( rec != null ) {
					copyRecToPKey();
				}
			}
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbDefClass value ) {
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbDefClass ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbDefClassRec" );
		}
		rec = value;
		copyRecToPKey();
		optionalParentBaseDefClass = null;
	}

	@Override
	public IGiKbDefClass getDefClassRec() {
		return( (IGiKbDefClass)getRec() );
	}

	@Override
	public $implCommaIJavaOptAtomType$ getPKey() {
		return( pKey );
	}

	@Override
	public void setPKey( $implCommaIJavaOptAtomType$ value ) {
		if( pKey != value ) {
       		pKey = value;
			copyPKeyToRec();
		}
	}

	@Override
	public boolean getIsNew() {
		return( isNew );
	}

	@Override
	public void setIsNew( boolean value ) {
		isNew = value;
	}

	@Override
	public IGiKbDefClassEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbDefClassObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbDefClassObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getDefClassTableObj().lockDefClass( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getDefClassTableObj().newEditInstance( lockobj );
		return( (IGiKbDefClassEditObj)edit );
	}

	@Override
	public void endEdit() {
		edit = null;
	}

	@Override
	public IGiKbDefClassEditObj getEdit() {
		return( edit );
	}

	@Override
	public IGiKbDefClassEditObj getEditAsDefClass() {
		return( (IGiKbDefClassEditObj)edit );
	}

	@Override
	public short getRequiredId() {
		return( getPKey() );
	}

	@Override
	public IGiKbDefClassObj getOptionalParentBaseDefClass() {
		return( getOptionalParentBaseDefClass( false ) );
	}

	@Override
	public IGiKbDefClassObj getOptionalParentBaseDefClass( boolean forceRead ) {
		if( ( optionalParentBaseDefClass == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getDefClassRec().getOptionalBaseId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalParentBaseDefClass = ((IGiKbSchemaObj)getSchema()).getDefClassTableObj().readDefClassByIdIdx( getDefClassRec().getOptionalBaseId(), forceRead );
			}
		}
		return( optionalParentBaseDefClass );
	}

	@Override
	public String getRequiredName() {
		return( getDefClassRec().getRequiredName() );
	}

	@Override
	public Short getOptionalBaseId() {
		return( getDefClassRec().getOptionalBaseId() );
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			if (getPKey() != rec.getPKey()) {
				rec.setPKey(getPKey());
			}
		}
		if( edit != null ) {
			edit.copyPKeyToRec();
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
}
