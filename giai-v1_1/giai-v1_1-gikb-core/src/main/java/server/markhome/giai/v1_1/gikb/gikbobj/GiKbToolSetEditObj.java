// Description: Java 25 edit object instance implementation for GiKb ToolSet.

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

public class GiKbToolSetEditObj
	implements IGiKbToolSetEditObj
{
	protected IGiKbToolSetObj orig;
	protected IGiKbToolSet rec;
	protected IGiKbToolObj requiredLookupTool0;
	protected IGiKbToolObj optionalLookupTool1;
	protected IGiKbToolObj optionalLookupTool2;
	protected IGiKbToolObj optionalLookupTool3;
	protected IGiKbToolObj optionalLookupTool4;
	protected IGiKbToolObj optionalLookupTool5;
	protected IGiKbToolObj optionalLookupTool6;
	protected IGiKbToolObj optionalLookupTool7;

	public GiKbToolSetEditObj( IGiKbToolSetObj argOrig ) {
		orig = argOrig;
		getRec();
		IGiKbToolSet origRec = orig.getRec();
		rec.set( origRec );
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
		return( ((IGiKbSchemaObj)orig.getSchema()).getToolSetTableObj().getClassCode() );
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
		// We realise this so that it's record will get copied to orig during realization
		IGiKbToolSetObj retobj = getSchema().getToolSetTableObj().realiseToolSet( (IGiKbToolSetObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsToolSet().forget();
	}

	@Override
	public IGiKbToolSetObj read() {
		IGiKbToolSetObj retval = getOrigAsToolSet().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbToolSetObj read( boolean forceRead ) {
		IGiKbToolSetObj retval = getOrigAsToolSet().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbToolSetObj create() {
		copyRecToOrig();
		IGiKbToolSetObj retobj = ((IGiKbSchemaObj)getOrigAsToolSet().getSchema()).getToolSetTableObj().createToolSet( getOrigAsToolSet() );
		if( retobj == getOrigAsToolSet() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbToolSetEditObj update() {
		getSchema().getToolSetTableObj().updateToolSet( (IGiKbToolSetObj)this );
		return( null );
	}

	@Override
	public GiKbToolSetEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getToolSetTableObj().deleteToolSet( getOrigAsToolSet() );
		return( null );
	}

	@Override
	public IGiKbToolSetTableObj getToolSetTable() {
		return( orig.getSchema().getToolSetTableObj() );
	}

	@Override
	public IGiKbToolSetEditObj getEdit() {
		return( (IGiKbToolSetEditObj)this );
	}

	@Override
	public IGiKbToolSetEditObj getEditAsToolSet() {
		return( (IGiKbToolSetEditObj)this );
	}

	@Override
	public IGiKbToolSetEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IGiKbToolSetObj getOrig() {
		return( orig );
	}

	@Override
	public IGiKbToolSetObj getOrigAsToolSet() {
		return( (IGiKbToolSetObj)orig );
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
	public IGiKbToolSet getRec() {
		if( rec == null ) {
			rec = getOrigAsToolSet().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryToolSet().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbToolSet value ) {
		if( rec != value ) {
			rec = value;
			requiredLookupTool0 = null;
			optionalLookupTool1 = null;
			optionalLookupTool2 = null;
			optionalLookupTool3 = null;
			optionalLookupTool4 = null;
			optionalLookupTool5 = null;
			optionalLookupTool6 = null;
			optionalLookupTool7 = null;
		}
	}

	@Override
	public IGiKbToolSet getToolSetRec() {
		return( (IGiKbToolSet)getRec() );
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
		return( getToolSetRec().getRequiredName() );
	}

	@Override
	public void setRequiredName( String value ) {
		if( getToolSetRec().getRequiredName() != value ) {
			getToolSetRec().setRequiredName( value );
		}
	}

	@Override
	public String getOptionalDescr() {
		return( getToolSetRec().getOptionalDescr() );
	}

	@Override
	public void setOptionalDescr( String value ) {
		if( getToolSetRec().getOptionalDescr() != value ) {
			getToolSetRec().setOptionalDescr( value );
		}
	}

	@Override
	public String getOptionalRevisionString() {
		return( getToolSetRec().getOptionalRevisionString() );
	}

	@Override
	public void setOptionalRevisionString( String value ) {
		if( getToolSetRec().getOptionalRevisionString() != value ) {
			getToolSetRec().setOptionalRevisionString( value );
		}
	}

	@Override
	public boolean getRequiredIsSupported() {
		return( getToolSetRec().getRequiredIsSupported() );
	}

	@Override
	public void setRequiredIsSupported( boolean value ) {
		if( getToolSetRec().getRequiredIsSupported() != value ) {
			getToolSetRec().setRequiredIsSupported( value );
		}
	}

	@Override
	public boolean getRequiredGenerate() {
		return( getToolSetRec().getRequiredGenerate() );
	}

	@Override
	public void setRequiredGenerate( boolean value ) {
		if( getToolSetRec().getRequiredGenerate() != value ) {
			getToolSetRec().setRequiredGenerate( value );
		}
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
	public IGiKbToolObj getRequiredLookupTool0() {
		return( getRequiredLookupTool0( false ) );
	}

	@Override
	public IGiKbToolObj getRequiredLookupTool0( boolean forceRead ) {
		if( forceRead || ( requiredLookupTool0 == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IGiKbToolObj obj = ((IGiKbSchemaObj)getOrigAsToolSet().getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getRequiredToolId0() );
				requiredLookupTool0 = obj;
			}
		}
		return( requiredLookupTool0 );
	}

	@Override
	public void setRequiredLookupTool0( IGiKbToolObj value ) {
		if( rec == null ) {
			getToolSetRec();
		}
		if( value != null ) {
			requiredLookupTool0 = value;
			getToolSetRec().setRequiredLookupTool0(value.getToolRec());
		}
		else {
			requiredLookupTool0 = null;
			getToolSetRec().setRequiredLookupTool0((IGiKbTool)null);
		}
		requiredLookupTool0 = value;
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool1() {
		return( getOptionalLookupTool1( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool1( boolean forceRead ) {
		if( forceRead || ( optionalLookupTool1 == null ) ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId1() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbToolObj obj = ((IGiKbSchemaObj)getOrigAsToolSet().getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId1() );
				optionalLookupTool1 = obj;
			}
		}
		return( optionalLookupTool1 );
	}

	@Override
	public void setOptionalLookupTool1( IGiKbToolObj value ) {
		if( rec == null ) {
			getToolSetRec();
		}
		if( value != null ) {
			optionalLookupTool1 = value;
			getToolSetRec().setOptionalLookupTool1(value.getToolRec());
		}
		else {
			optionalLookupTool1 = null;
			getToolSetRec().setOptionalLookupTool1((IGiKbTool)null);
		}
		optionalLookupTool1 = value;
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool2() {
		return( getOptionalLookupTool2( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool2( boolean forceRead ) {
		if( forceRead || ( optionalLookupTool2 == null ) ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId2() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbToolObj obj = ((IGiKbSchemaObj)getOrigAsToolSet().getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId2() );
				optionalLookupTool2 = obj;
			}
		}
		return( optionalLookupTool2 );
	}

	@Override
	public void setOptionalLookupTool2( IGiKbToolObj value ) {
		if( rec == null ) {
			getToolSetRec();
		}
		if( value != null ) {
			optionalLookupTool2 = value;
			getToolSetRec().setOptionalLookupTool2(value.getToolRec());
		}
		else {
			optionalLookupTool2 = null;
			getToolSetRec().setOptionalLookupTool2((IGiKbTool)null);
		}
		optionalLookupTool2 = value;
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool3() {
		return( getOptionalLookupTool3( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool3( boolean forceRead ) {
		if( forceRead || ( optionalLookupTool3 == null ) ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId3() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbToolObj obj = ((IGiKbSchemaObj)getOrigAsToolSet().getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId3() );
				optionalLookupTool3 = obj;
			}
		}
		return( optionalLookupTool3 );
	}

	@Override
	public void setOptionalLookupTool3( IGiKbToolObj value ) {
		if( rec == null ) {
			getToolSetRec();
		}
		if( value != null ) {
			optionalLookupTool3 = value;
			getToolSetRec().setOptionalLookupTool3(value.getToolRec());
		}
		else {
			optionalLookupTool3 = null;
			getToolSetRec().setOptionalLookupTool3((IGiKbTool)null);
		}
		optionalLookupTool3 = value;
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool4() {
		return( getOptionalLookupTool4( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool4( boolean forceRead ) {
		if( forceRead || ( optionalLookupTool4 == null ) ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId4() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbToolObj obj = ((IGiKbSchemaObj)getOrigAsToolSet().getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId4() );
				optionalLookupTool4 = obj;
			}
		}
		return( optionalLookupTool4 );
	}

	@Override
	public void setOptionalLookupTool4( IGiKbToolObj value ) {
		if( rec == null ) {
			getToolSetRec();
		}
		if( value != null ) {
			optionalLookupTool4 = value;
			getToolSetRec().setOptionalLookupTool4(value.getToolRec());
		}
		else {
			optionalLookupTool4 = null;
			getToolSetRec().setOptionalLookupTool4((IGiKbTool)null);
		}
		optionalLookupTool4 = value;
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool5() {
		return( getOptionalLookupTool5( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool5( boolean forceRead ) {
		if( forceRead || ( optionalLookupTool5 == null ) ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId5() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbToolObj obj = ((IGiKbSchemaObj)getOrigAsToolSet().getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId5() );
				optionalLookupTool5 = obj;
			}
		}
		return( optionalLookupTool5 );
	}

	@Override
	public void setOptionalLookupTool5( IGiKbToolObj value ) {
		if( rec == null ) {
			getToolSetRec();
		}
		if( value != null ) {
			optionalLookupTool5 = value;
			getToolSetRec().setOptionalLookupTool5(value.getToolRec());
		}
		else {
			optionalLookupTool5 = null;
			getToolSetRec().setOptionalLookupTool5((IGiKbTool)null);
		}
		optionalLookupTool5 = value;
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool6() {
		return( getOptionalLookupTool6( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool6( boolean forceRead ) {
		if( forceRead || ( optionalLookupTool6 == null ) ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId6() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbToolObj obj = ((IGiKbSchemaObj)getOrigAsToolSet().getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId6() );
				optionalLookupTool6 = obj;
			}
		}
		return( optionalLookupTool6 );
	}

	@Override
	public void setOptionalLookupTool6( IGiKbToolObj value ) {
		if( rec == null ) {
			getToolSetRec();
		}
		if( value != null ) {
			optionalLookupTool6 = value;
			getToolSetRec().setOptionalLookupTool6(value.getToolRec());
		}
		else {
			optionalLookupTool6 = null;
			getToolSetRec().setOptionalLookupTool6((IGiKbTool)null);
		}
		optionalLookupTool6 = value;
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool7() {
		return( getOptionalLookupTool7( false ) );
	}

	@Override
	public IGiKbToolObj getOptionalLookupTool7( boolean forceRead ) {
		if( forceRead || ( optionalLookupTool7 == null ) ) {
			boolean anyMissing = false;
			if( getToolSetRec().getOptionalToolId7() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbToolObj obj = ((IGiKbSchemaObj)getOrigAsToolSet().getSchema()).getToolTableObj().readToolByIdIdx( getToolSetRec().getOptionalToolId7() );
				optionalLookupTool7 = obj;
			}
		}
		return( optionalLookupTool7 );
	}

	@Override
	public void setOptionalLookupTool7( IGiKbToolObj value ) {
		if( rec == null ) {
			getToolSetRec();
		}
		if( value != null ) {
			optionalLookupTool7 = value;
			getToolSetRec().setOptionalLookupTool7(value.getToolRec());
		}
		else {
			optionalLookupTool7 = null;
			getToolSetRec().setOptionalLookupTool7((IGiKbTool)null);
		}
		optionalLookupTool7 = value;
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
		IGiKbToolSet origRec = getOrigAsToolSet().getToolSetRec();
		IGiKbToolSet myRec = getToolSetRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbToolSet origRec = getOrigAsToolSet().getToolSetRec();
		IGiKbToolSet myRec = getToolSetRec();
		myRec.set( origRec );
	}
}
