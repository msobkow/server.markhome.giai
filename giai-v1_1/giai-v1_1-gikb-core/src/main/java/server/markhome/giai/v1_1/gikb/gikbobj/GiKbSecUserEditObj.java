// Description: Java 25 edit object instance implementation for GiKb SecUser.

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

public class GiKbSecUserEditObj
	implements IGiKbSecUserEditObj
{
	protected IGiKbSecUserObj orig;
	protected IGiKbSecUser rec;
	protected IGiKbSecUserObj createdBy = null;
	protected IGiKbSecUserObj updatedBy = null;
	protected List<IGiKbSecDeviceObj> optionalComponentsSecDev;
	protected IGiKbSecDeviceObj optionalLookupDefDev;
	protected List<IGiKbSecSessionObj> optionalComponentsSecSess;
	protected List<IGiKbSecSessionObj> optionalChildrenSecProxy;
	protected List<IGiKbSecGrpMembObj> optionalChildrenSecGrpMemb;
	protected List<IGiKbTSecGrpMembObj> optionalChildrenTSecGrpMemb;

	public GiKbSecUserEditObj( IGiKbSecUserObj argOrig ) {
		orig = argOrig;
		getRec();
		IGiKbSecUser origRec = orig.getRec();
		rec.set( origRec );
		optionalLookupDefDev = null;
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
	public void setCreatedBy( IGiKbSecUserObj value ) {
		createdBy = value;
		if( value != null ) {
			getRec().setCreatedByUserId( value.getRequiredSecUserId() );
		}
	}

	@Override
	public void setCreatedAt( LocalDateTime value ) {
		getRec().setCreatedAt( value );
	}

	@Override
	public void setUpdatedBy( IGiKbSecUserObj value ) {
		updatedBy = value;
		if( value != null ) {
			getRec().setUpdatedByUserId( value.getRequiredSecUserId() );
		}
	}

	@Override
	public void setUpdatedAt( LocalDateTime value ) {
		getRec().setUpdatedAt( value );
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getSecUserTableObj().getClassCode() );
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
		// We realise this so that it's record will get copied to orig during realization
		IGiKbSecUserObj retobj = getSchema().getSecUserTableObj().realiseSecUser( (IGiKbSecUserObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsSecUser().forget();
	}

	@Override
	public IGiKbSecUserObj read() {
		IGiKbSecUserObj retval = getOrigAsSecUser().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbSecUserObj read( boolean forceRead ) {
		IGiKbSecUserObj retval = getOrigAsSecUser().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbSecUserObj create() {
		copyRecToOrig();
		IGiKbSecUserObj retobj = ((IGiKbSchemaObj)getOrigAsSecUser().getSchema()).getSecUserTableObj().createSecUser( getOrigAsSecUser() );
		if( retobj == getOrigAsSecUser() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbSecUserEditObj update() {
		getSchema().getSecUserTableObj().updateSecUser( (IGiKbSecUserObj)this );
		return( null );
	}

	@Override
	public GiKbSecUserEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getSecUserTableObj().deleteSecUser( getOrigAsSecUser() );
		return( null );
	}

	@Override
	public IGiKbSecUserTableObj getSecUserTable() {
		return( orig.getSchema().getSecUserTableObj() );
	}

	@Override
	public IGiKbSecUserEditObj getEdit() {
		return( (IGiKbSecUserEditObj)this );
	}

	@Override
	public IGiKbSecUserEditObj getEditAsSecUser() {
		return( (IGiKbSecUserEditObj)this );
	}

	@Override
	public IGiKbSecUserEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IGiKbSecUserObj getOrig() {
		return( orig );
	}

	@Override
	public IGiKbSecUserObj getOrigAsSecUser() {
		return( (IGiKbSecUserObj)orig );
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
	public IGiKbSecUser getRec() {
		if( rec == null ) {
			rec = getOrigAsSecUser().getSchema().getGiKbBackingStore().getGiKbFactory().getFactorySecUser().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbSecUser value ) {
		if( rec != value ) {
			rec = value;
			optionalLookupDefDev = null;
		}
	}

	@Override
	public IGiKbSecUser getSecUserRec() {
		return( (IGiKbSecUser)getRec() );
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
	public UUID getRequiredSecUserId() {
		return( getPKey() );
	}

	@Override
	public void setRequiredSecUserId(UUID value) {
		if (getPKey() != value) {
			setPKey(value);
			optionalComponentsSecDev = null;
			optionalLookupDefDev = null;
			optionalComponentsSecSess = null;
			optionalChildrenSecProxy = null;
			optionalChildrenSecGrpMemb = null;
			optionalChildrenTSecGrpMemb = null;
		}
	}

	@Override
	public String getRequiredLoginId() {
		return( getSecUserRec().getRequiredLoginId() );
	}

	@Override
	public void setRequiredLoginId( String value ) {
		if( getSecUserRec().getRequiredLoginId() != value ) {
			getSecUserRec().setRequiredLoginId( value );
		}
	}

	@Override
	public String getRequiredEMailAddress() {
		return( getSecUserRec().getRequiredEMailAddress() );
	}

	@Override
	public void setRequiredEMailAddress( String value ) {
		if( getSecUserRec().getRequiredEMailAddress() != value ) {
			getSecUserRec().setRequiredEMailAddress( value );
		}
	}

	@Override
	public UUID getOptionalEMailConfirmUuid() {
		return( getSecUserRec().getOptionalEMailConfirmUuid() );
	}

	@Override
	public void setOptionalEMailConfirmUuid( UUID value ) {
		if( getSecUserRec().getOptionalEMailConfirmUuid() != value ) {
			getSecUserRec().setOptionalEMailConfirmUuid( value );
		}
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
	public void setRequiredPasswordHash( String value ) {
		if( getSecUserRec().getRequiredPasswordHash() != value ) {
			getSecUserRec().setRequiredPasswordHash( value );
		}
	}

	@Override
	public UUID getOptionalPasswordResetUuid() {
		return( getSecUserRec().getOptionalPasswordResetUuid() );
	}

	@Override
	public void setOptionalPasswordResetUuid( UUID value ) {
		if( getSecUserRec().getOptionalPasswordResetUuid() != value ) {
			getSecUserRec().setOptionalPasswordResetUuid( value );
		}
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
		if( forceRead || ( optionalLookupDefDev == null ) ) {
			boolean anyMissing = false;
			if( getSecUserRec().getOptionalDfltDevUserId() == null ) {
				anyMissing = true;
			}
			if( getSecUserRec().getOptionalDfltDevName() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbSecDeviceObj obj = ((IGiKbSchemaObj)getOrigAsSecUser().getSchema()).getSecDeviceTableObj().readSecDeviceByIdIdx( getSecUserRec().getOptionalDfltDevUserId(),
					getSecUserRec().getOptionalDfltDevName() );
				optionalLookupDefDev = obj;
			}
		}
		return( optionalLookupDefDev );
	}

	@Override
	public void setOptionalLookupDefDev( IGiKbSecDeviceObj value ) {
		if( rec == null ) {
			getSecUserRec();
		}
		if( value != null ) {
			optionalLookupDefDev = value;
			getSecUserRec().setOptionalLookupDefDev(value.getSecDeviceRec());
		}
		else {
			optionalLookupDefDev = null;
			getSecUserRec().setOptionalLookupDefDev((IGiKbSecDevice)null);
		}
		optionalLookupDefDev = value;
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
		IGiKbSecUser origRec = getOrigAsSecUser().getSecUserRec();
		IGiKbSecUser myRec = getSecUserRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbSecUser origRec = getOrigAsSecUser().getSecUserRec();
		IGiKbSecUser myRec = getSecUserRec();
		myRec.set( origRec );
	}
}
