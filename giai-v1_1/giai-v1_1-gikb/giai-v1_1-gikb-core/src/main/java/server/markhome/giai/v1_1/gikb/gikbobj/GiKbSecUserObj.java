// Description: Java 25 base object instance implementation for SecUser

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

public class GiKbSecUserObj
	implements IGiKbSecUserObj
{
	protected IGiKbSecUserObj createdBy = null;
	protected IGiKbSecUserObj updatedBy = null;
	protected boolean isNew;
	protected IGiKbSecUserEditObj edit;
	protected IGiKbSchemaObj schema;
	protected $implCommaIJavaOptAtomType$ pKey;
	protected IGiKbSecUser rec;
	protected List<IGiKbSecDeviceObj> optionalComponentsSecDev;
	protected IGiKbSecDeviceObj optionalLookupDefDev;
	protected List<IGiKbSecSessionObj> optionalComponentsSecSess;
	protected List<IGiKbSecSessionObj> optionalChildrenSecProxy;
	protected List<IGiKbSecGrpMembObj> optionalChildrenSecGrpMemb;
	protected List<IGiKbTSecGrpMembObj> optionalChildrenTSecGrpMemb;

	public GiKbSecUserObj() {
		isNew = true;
		optionalLookupDefDev = null;
	}

	public GiKbSecUserObj( IGiKbSchemaObj argSchema ) {
		schema = argSchema;
		isNew = true;
		edit = null;
		optionalLookupDefDev = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getSecUserTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "SecUser" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( null );
	}

	@Override
	public String getObjName() {
		String objName;
		objName = getRequiredLoginId();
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
		if( subObj == null ) {
			try {
				if (nextName == null) {
					throw new CFNullArgumentException(getClass(), "getNamedObject", 0, "RequiredDevName");
				}
				String natNextName = nextName;
				subObj = ((IGiKbSchemaObj)getSchema()).getSecDeviceTableObj().readSecDeviceByNameIdx( getRequiredSecUserId(),
				natNextName, false );
			}
			catch (Throwable th) {
				subObj = null;
			}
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
	public IGiKbSecUserObj realise() {
		IGiKbSecUserObj retobj = ((IGiKbSchemaObj)getSchema()).getSecUserTableObj().realiseSecUser(
			(IGiKbSecUserObj)this );
		return( (IGiKbSecUserObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getSecUserTableObj().reallyDeepDisposeSecUser( (IGiKbSecUserObj)this );
	}

	@Override
	public IGiKbSecUserObj read() {
		IGiKbSecUserObj retobj = ((IGiKbSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( getPKey(), false );
		return( (IGiKbSecUserObj)retobj );
	}

	@Override
	public IGiKbSecUserObj read( boolean forceRead ) {
		IGiKbSecUserObj retobj = ((IGiKbSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( getPKey(), forceRead );
		return( (IGiKbSecUserObj)retobj );
	}

	@Override
	public IGiKbSecUserTableObj getSecUserTable() {
		return( ((IGiKbSchemaObj)getSchema()).getSecUserTableObj() );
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
	public IGiKbSecUser getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactorySecUser().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableSecUser().readDerivedByIdIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
						getPKey() );
				if( rec != null ) {
					copyRecToPKey();
				}
			}
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbSecUser value ) {
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbSecUser ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbSecUserRec" );
		}
		rec = value;
		copyRecToPKey();
		optionalLookupDefDev = null;
	}

	@Override
	public IGiKbSecUser getSecUserRec() {
		return( (IGiKbSecUser)getRec() );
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
	public IGiKbSecUserEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbSecUserObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbSecUserObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getSecUserTableObj().lockSecUser( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getSecUserTableObj().newEditInstance( lockobj );
		return( (IGiKbSecUserEditObj)edit );
	}

	@Override
	public void endEdit() {
		edit = null;
	}

	@Override
	public IGiKbSecUserEditObj getEdit() {
		return( edit );
	}

	@Override
	public IGiKbSecUserEditObj getEditAsSecUser() {
		return( (IGiKbSecUserEditObj)edit );
	}

	@Override
	public IGiKbSecUserObj getCreatedBy() {
		if( createdBy == null ) {
			IGiKbSecUser rec = getRec();
			createdBy = ((IGiKbSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( rec.getCreatedByUserId() );
		}
		return( createdBy );
	}

	@Override
	public LocalDateTime getCreatedAt() {
		return( getRec().getCreatedAt() );
	}

	@Override
	public IGiKbSecUserObj getUpdatedBy() {
		if( updatedBy == null ) {
			IGiKbSecUser rec = getRec();
			updatedBy = ((IGiKbSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( rec.getUpdatedByUserId() );
		}
		return( updatedBy );
	}

	@Override
	public LocalDateTime getUpdatedAt() {
		return( getRec().getUpdatedAt() );
	}

	@Override
	public UUID getRequiredSecUserId() {
		return( getPKey() );
	}

	@Override
	public List<IGiKbSecDeviceObj> getOptionalComponentsSecDev() {
		List<IGiKbSecDeviceObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecDeviceTableObj().readSecDeviceByUserIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbSecDeviceObj> getOptionalComponentsSecDev( boolean forceRead ) {
		List<IGiKbSecDeviceObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecDeviceTableObj().readSecDeviceByUserIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public IGiKbSecDeviceObj getOptionalLookupDefDev() {
		return( getOptionalLookupDefDev( false ) );
	}

	@Override
	public IGiKbSecDeviceObj getOptionalLookupDefDev( boolean forceRead ) {
		if( ( optionalLookupDefDev == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getSecUserRec().getOptionalDfltDevUserId() == null ) {
				anyMissing = true;
			}
			if( getSecUserRec().getOptionalDfltDevName() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupDefDev = ((IGiKbSchemaObj)getSchema()).getSecDeviceTableObj().readSecDeviceByIdIdx( getSecUserRec().getOptionalDfltDevUserId(),
					getSecUserRec().getOptionalDfltDevName(), forceRead );
			}
		}
		return( optionalLookupDefDev );
	}

	@Override
	public List<IGiKbSecSessionObj> getOptionalComponentsSecSess() {
		List<IGiKbSecSessionObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecSessionTableObj().readSecSessionBySecUserIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbSecSessionObj> getOptionalComponentsSecSess( boolean forceRead ) {
		List<IGiKbSecSessionObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecSessionTableObj().readSecSessionBySecUserIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IGiKbSecSessionObj> getOptionalChildrenSecProxy() {
		List<IGiKbSecSessionObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecSessionTableObj().readSecSessionBySecProxyIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbSecSessionObj> getOptionalChildrenSecProxy( boolean forceRead ) {
		List<IGiKbSecSessionObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecSessionTableObj().readSecSessionBySecProxyIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IGiKbSecGrpMembObj> getOptionalChildrenSecGrpMemb() {
		List<IGiKbSecGrpMembObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGrpMembTableObj().readSecGrpMembByUserIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbSecGrpMembObj> getOptionalChildrenSecGrpMemb( boolean forceRead ) {
		List<IGiKbSecGrpMembObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getSecGrpMembTableObj().readSecGrpMembByUserIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> getOptionalChildrenTSecGrpMemb() {
		List<IGiKbTSecGrpMembObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getTSecGrpMembTableObj().readTSecGrpMembByUserIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbTSecGrpMembObj> getOptionalChildrenTSecGrpMemb( boolean forceRead ) {
		List<IGiKbTSecGrpMembObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getTSecGrpMembTableObj().readTSecGrpMembByUserIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public String getRequiredLoginId() {
		return( getSecUserRec().getRequiredLoginId() );
	}

	@Override
	public String getRequiredEMailAddress() {
		return( getSecUserRec().getRequiredEMailAddress() );
	}

	@Override
	public UUID getOptionalEMailConfirmUuid() {
		return( getSecUserRec().getOptionalEMailConfirmUuid() );
	}

	@Override
	public UUID getOptionalDfltDevUserId() {
		return( getSecUserRec().getOptionalDfltDevUserId() );
	}

	@Override
	public String getOptionalDfltDevName() {
		return( getSecUserRec().getOptionalDfltDevName() );
	}

	@Override
	public String getRequiredPasswordHash() {
		return( getSecUserRec().getRequiredPasswordHash() );
	}

	@Override
	public UUID getOptionalPasswordResetUuid() {
		return( getSecUserRec().getOptionalPasswordResetUuid() );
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
