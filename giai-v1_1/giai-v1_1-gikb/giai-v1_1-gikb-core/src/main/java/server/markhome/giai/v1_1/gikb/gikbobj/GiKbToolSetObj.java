// Description: Java 25 base object instance implementation for ToolSet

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

public class GiKbToolSetObj
	implements IGiKbToolSetObj
{
	protected boolean isNew;
	protected IGiKbToolSetEditObj edit;
	protected IGiKbSchemaObj schema;
	protected $implCommaIJavaOptAtomType$ pKey;
	protected IGiKbToolSet rec;
	protected IGiKbToolObj requiredLookupTool0;
	protected IGiKbToolObj optionalLookupTool1;
	protected IGiKbToolObj optionalLookupTool2;
	protected IGiKbToolObj optionalLookupTool3;
	protected IGiKbToolObj optionalLookupTool4;
	protected IGiKbToolObj optionalLookupTool5;
	protected IGiKbToolObj optionalLookupTool6;
	protected IGiKbToolObj optionalLookupTool7;

	public GiKbToolSetObj() {
		isNew = true;
		requiredLookupTool0 = null;
		optionalLookupTool1 = null;
		optionalLookupTool2 = null;
		optionalLookupTool3 = null;
		optionalLookupTool4 = null;
		optionalLookupTool5 = null;
		optionalLookupTool6 = null;
		optionalLookupTool7 = null;
	}

	public GiKbToolSetObj( IGiKbSchemaObj argSchema ) {
		schema = argSchema;
		isNew = true;
		edit = null;
		requiredLookupTool0 = null;
		optionalLookupTool1 = null;
		optionalLookupTool2 = null;
		optionalLookupTool3 = null;
		optionalLookupTool4 = null;
		optionalLookupTool5 = null;
		optionalLookupTool6 = null;
		optionalLookupTool7 = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getToolSetTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "ToolSet" );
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
	public IGiKbToolSetObj realise() {
		IGiKbToolSetObj retobj = ((IGiKbSchemaObj)getSchema()).getToolSetTableObj().realiseToolSet(
			(IGiKbToolSetObj)this );
		return( (IGiKbToolSetObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getToolSetTableObj().reallyDeepDisposeToolSet( (IGiKbToolSetObj)this );
	}

	@Override
	public IGiKbToolSetObj read() {
		IGiKbToolSetObj retobj = ((IGiKbSchemaObj)getSchema()).getToolSetTableObj().readToolSetByIdIdx( getPKey(), false );
		return( (IGiKbToolSetObj)retobj );
	}

	@Override
	public IGiKbToolSetObj read( boolean forceRead ) {
		IGiKbToolSetObj retobj = ((IGiKbSchemaObj)getSchema()).getToolSetTableObj().readToolSetByIdIdx( getPKey(), forceRead );
		return( (IGiKbToolSetObj)retobj );
	}

	@Override
	public IGiKbToolSetTableObj getToolSetTable() {
		return( ((IGiKbSchemaObj)getSchema()).getToolSetTableObj() );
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
	public IGiKbToolSet getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableToolSet().readDerivedByIdIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
						getPKey() );
				if( rec != null ) {
					copyRecToPKey();
				}
			}
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbToolSet value ) {
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbToolSet ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbToolSetRec" );
		}
		rec = value;
		copyRecToPKey();
		requiredLookupTool0 = null;
		optionalLookupTool1 = null;
		optionalLookupTool2 = null;
		optionalLookupTool3 = null;
		optionalLookupTool4 = null;
		optionalLookupTool5 = null;
		optionalLookupTool6 = null;
		optionalLookupTool7 = null;
	}

	@Override
	public IGiKbToolSet getToolSetRec() {
		return( (IGiKbToolSet)getRec() );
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
	public IGiKbToolSetEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbToolSetObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbToolSetObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getToolSetTableObj().lockToolSet( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getToolSetTableObj().newEditInstance( lockobj );
		return( (IGiKbToolSetEditObj)edit );
	}

	@Override
	public void endEdit() {
		edit = null;
	}

	@Override
	public IGiKbToolSetEditObj getEdit() {
		return( edit );
	}

	@Override
	public IGiKbToolSetEditObj getEditAsToolSet() {
		return( (IGiKbToolSetEditObj)edit );
	}

	@Override
	public short getRequiredId() {
		return( getPKey() );
	}

	@Override
	public IGiKbToolObj getRequiredLookupTool0() {
		return( getRequiredLookupTool0( false ) );
	}

	@Override
	public IGiKbToolObj getRequiredLookupTool0( boolean forceRead ) {
		if( ( requiredLookupTool0 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredLookupTool0 = ((IGiKbSchemaObj)getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getRequiredToolId0(), forceRead );
			}
		}
		return( requiredLookupTool0 );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool1() {
		return( getOptionalLookupTool1( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool1( boolean forceRead ) {
		if( ( optionalLookupTool1 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId1() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool1 = ((IGiKbSchemaObj)getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId1(), forceRead );
			}
		}
		return( optionalLookupTool1 );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool2() {
		return( getOptionalLookupTool2( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool2( boolean forceRead ) {
		if( ( optionalLookupTool2 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId2() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool2 = ((IGiKbSchemaObj)getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId2(), forceRead );
			}
		}
		return( optionalLookupTool2 );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool3() {
		return( getOptionalLookupTool3( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool3( boolean forceRead ) {
		if( ( optionalLookupTool3 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId3() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool3 = ((IGiKbSchemaObj)getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId3(), forceRead );
			}
		}
		return( optionalLookupTool3 );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool4() {
		return( getOptionalLookupTool4( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool4( boolean forceRead ) {
		if( ( optionalLookupTool4 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId4() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool4 = ((IGiKbSchemaObj)getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId4(), forceRead );
			}
		}
		return( optionalLookupTool4 );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool5() {
		return( getOptionalLookupTool5( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool5( boolean forceRead ) {
		if( ( optionalLookupTool5 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId5() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool5 = ((IGiKbSchemaObj)getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId5(), forceRead );
			}
		}
		return( optionalLookupTool5 );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool6() {
		return( getOptionalLookupTool6( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool6( boolean forceRead ) {
		if( ( optionalLookupTool6 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId6() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool6 = ((IGiKbSchemaObj)getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId6(), forceRead );
			}
		}
		return( optionalLookupTool6 );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool7() {
		return( getOptionalLookupTool7( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool7( boolean forceRead ) {
		if( ( optionalLookupTool7 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId7() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupTool7 = ((IGiKbSchemaObj)getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId7(), forceRead );
			}
		}
		return( optionalLookupTool7 );
	}

	@Override
	public String getRequiredName() {
		return( getToolSetRec().getRequiredName() );
	}

	@Override
	public String getOptionalDescr() {
		return( getToolSetRec().getOptionalDescr() );
	}

	@Override
	public String getOptionalRevisionString() {
		return( getToolSetRec().getOptionalRevisionString() );
	}

	@Override
	public boolean getRequiredIsSupported() {
		return( getToolSetRec().getRequiredIsSupported() );
	}

	@Override
	public boolean getRequiredGenerate() {
		return( getToolSetRec().getRequiredGenerate() );
	}

	@Override
	public short getRequiredToolId0() {
		return( getToolSetRec().getRequiredToolId0() );
	}

	@Override
	public Short getOptionalToolId1() {
		return( getToolSetRec().getOptionalToolId1() );
	}

	@Override
	public Short getOptionalToolId2() {
		return( getToolSetRec().getOptionalToolId2() );
	}

	@Override
	public Short getOptionalToolId3() {
		return( getToolSetRec().getOptionalToolId3() );
	}

	@Override
	public Short getOptionalToolId4() {
		return( getToolSetRec().getOptionalToolId4() );
	}

	@Override
	public Short getOptionalToolId5() {
		return( getToolSetRec().getOptionalToolId5() );
	}

	@Override
	public Short getOptionalToolId6() {
		return( getToolSetRec().getOptionalToolId6() );
	}

	@Override
	public Short getOptionalToolId7() {
		return( getToolSetRec().getOptionalToolId7() );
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
