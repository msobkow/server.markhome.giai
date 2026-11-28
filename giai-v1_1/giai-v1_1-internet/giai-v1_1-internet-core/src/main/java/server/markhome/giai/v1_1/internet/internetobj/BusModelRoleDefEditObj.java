// Description: Java 25 edit object instance implementation for BusModel RoleDef.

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

package server.markhome.giai.v1_1.internet.internetobj;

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelprot.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

public class BusModelRoleDefEditObj
	implements IBusModelRoleDefEditObj
{
	protected IBusModelRoleDefObj orig;
	protected IBusModelRoleDef rec;
	protected ISecureSecUserObj createdBy = null;
	protected ISecureSecUserObj updatedBy = null;
	protected IBusModelScopeObj requiredContainerScopeDef;
	protected IBusModelSchemaDefObj optionalLookupDefSchema;

	public BusModelRoleDefEditObj( IBusModelRoleDefObj argOrig ) {
		orig = argOrig;
		getRec();
		IBusModelRoleDef origRec = orig.getRec();
		rec.set( origRec );
		requiredContainerScopeDef = null;
		optionalLookupDefSchema = null;
	}

	@Override
	public ISecureSecUserObj getCreatedBy() {
		if( createdBy == null ) {
			IBusModelRoleDef rec = getRec();
			createdBy = ((IBusModelSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( rec.getCreatedByUserId() );
		}
		return( createdBy );
	}

	@Override
	public LocalDateTime getCreatedAt() {
		return( getRec().getCreatedAt() );
	}

	@Override
	public ISecureSecUserObj getUpdatedBy() {
		if( updatedBy == null ) {
			IBusModelRoleDef rec = getRec();
			updatedBy = ((IBusModelSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( rec.getUpdatedByUserId() );
		}
		return( updatedBy );
	}

	@Override
	public LocalDateTime getUpdatedAt() {
		return( getRec().getUpdatedAt() );
	}

	@Override
	public void setCreatedBy( ISecureSecUserObj value ) {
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
	public void setUpdatedBy( ISecureSecUserObj value ) {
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
		return( ((IBusModelSchemaObj)orig.getSchema()).getRoleDefTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "RoleDef" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IBusModelScopeObj scope = getRequiredContainerScopeDef();
		return( scope );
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
				if( container instanceof IBusModelClusterObj ) {
					break;
				}
				else if( container instanceof IBusModelTenantObj ) {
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
				if( container instanceof IBusModelClusterObj ) {
					break;
				}
				else if( container instanceof IBusModelTenantObj ) {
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
			if( container instanceof ISecureClusterObj ) {
				container = null;
			}
			else if( container instanceof ISecureTenantObj ) {
				container = null;
			}
			else if( container instanceof IBusModelSchemaDefObj ) {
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
			if( container instanceof ISecureClusterObj ) {
				container = null;
			}
			else if( container instanceof ISecureTenantObj ) {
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
	public IBusModelRoleDefObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IBusModelRoleDefObj retobj = getSchema().getRoleDefTableObj().realiseRoleDef( (IBusModelRoleDefObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsRoleDef().forget();
	}

	@Override
	public IBusModelRoleDefObj read() {
		IBusModelRoleDefObj retval = getOrigAsRoleDef().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IBusModelRoleDefObj read( boolean forceRead ) {
		IBusModelRoleDefObj retval = getOrigAsRoleDef().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IBusModelRoleDefObj create() {
		copyRecToOrig();
		IBusModelRoleDefObj retobj = ((IBusModelSchemaObj)getOrigAsRoleDef().getSchema()).getRoleDefTableObj().createRoleDef( getOrigAsRoleDef() );
		if( retobj == getOrigAsRoleDef() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public BusModelRoleDefEditObj update() {
		getSchema().getRoleDefTableObj().updateRoleDef( (IBusModelRoleDefObj)this );
		return( null );
	}

	@Override
	public BusModelRoleDefEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getRoleDefTableObj().deleteRoleDef( getOrigAsRoleDef() );
		return( null );
	}

	@Override
	public IBusModelRoleDefTableObj getRoleDefTable() {
		return( orig.getSchema().getRoleDefTableObj() );
	}

	@Override
	public IBusModelRoleDefEditObj getEdit() {
		return( (IBusModelRoleDefEditObj)this );
	}

	@Override
	public IBusModelRoleDefEditObj getEditAsRoleDef() {
		return( (IBusModelRoleDefEditObj)this );
	}

	@Override
	public IBusModelRoleDefEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IBusModelRoleDefObj getOrig() {
		return( orig );
	}

	@Override
	public IBusModelRoleDefObj getOrigAsRoleDef() {
		return( (IBusModelRoleDefObj)orig );
	}

	@Override
	public IBusModelSchemaObj getSchema() {
		return( orig.getSchema() );
	}

	@Override
	public void setSchema( IBusModelSchemaObj value ) {
		orig.setSchema(value);
	}

	@Override
	public IBusModelRoleDef getRec() {
		if( rec == null ) {
			rec = getOrigAsRoleDef().getSchema().getBusModelBackingStore().getBusModelFactory().getFactoryRoleDef().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IBusModelRoleDef value ) {
		if( rec != value ) {
			rec = value;
			requiredContainerScopeDef = null;
			optionalLookupDefSchema = null;
		}
	}

	@Override
	public IBusModelRoleDef getRoleDefRec() {
		return( (IBusModelRoleDef)getRec() );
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
	public ICFKeyHash256 getRequiredId() {
		return( getPKey() );
	}

	@Override
	public void setRequiredId(ICFKeyHash256 value) {
		if (getPKey() != value) {
			setPKey(value);
		}
	}

	@Override
	public ICFKeyHash256 getRequiredScopeId() {
		return( getRoleDefRec().getRequiredScopeId() );
	}

	@Override
	public ICFKeyHash256 getOptionalDefSchemaId() {
		return( getRoleDefRec().getOptionalDefSchemaId() );
	}

	@Override
	public String getRequiredName() {
		return( getRoleDefRec().getRequiredName() );
	}

	@Override
	public void setRequiredName( String value ) {
		if( getRoleDefRec().getRequiredName() != value ) {
			getRoleDefRec().setRequiredName( value );
		}
	}

	@Override
	public String getRequiredEnables() {
		return( getRoleDefRec().getRequiredEnables() );
	}

	@Override
	public void setRequiredEnables( String value ) {
		if( getRoleDefRec().getRequiredEnables() != value ) {
			getRoleDefRec().setRequiredEnables( value );
		}
	}

	@Override
	public String getRequiredIncludes() {
		return( getRoleDefRec().getRequiredIncludes() );
	}

	@Override
	public void setRequiredIncludes( String value ) {
		if( getRoleDefRec().getRequiredIncludes() != value ) {
			getRoleDefRec().setRequiredIncludes( value );
		}
	}

	@Override
	public IBusModelScopeObj getRequiredContainerScopeDef() {
		return( getRequiredContainerScopeDef( false ) );
	}

	@Override
	public IBusModelScopeObj getRequiredContainerScopeDef( boolean forceRead ) {
		if( forceRead || ( requiredContainerScopeDef == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IBusModelScopeObj obj = ((IBusModelSchemaObj)getOrigAsRoleDef().getSchema()).getScopeTableObj().readScopeByIdIdx( getRoleDefRec().getRequiredScopeId() );
				requiredContainerScopeDef = obj;
				if( obj != null ) {
					requiredContainerScopeDef = obj;
				}
			}
		}
		return( requiredContainerScopeDef );
	}

	@Override
	public void setRequiredContainerScopeDef( IBusModelScopeObj value ) {
		if( rec == null ) {
			getRoleDefRec();
		}
		if( value != null ) {
			requiredContainerScopeDef = value;
			getRoleDefRec().setRequiredContainerScopeDef(value.getScopeRec());
		}
		requiredContainerScopeDef = value;
	}

	@Override
	public IBusModelSchemaDefObj getOptionalLookupDefSchema() {
		return( getOptionalLookupDefSchema( false ) );
	}

	@Override
	public IBusModelSchemaDefObj getOptionalLookupDefSchema( boolean forceRead ) {
		if( forceRead || ( optionalLookupDefSchema == null ) ) {
			boolean anyMissing = false;
			if( getRoleDefRec().getOptionalDefSchemaId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IBusModelSchemaDefObj obj = ((IBusModelSchemaObj)getOrigAsRoleDef().getSchema()).getSchemaDefTableObj().readSchemaDefByIdIdx( getRoleDefRec().getOptionalDefSchemaId() );
				optionalLookupDefSchema = obj;
			}
		}
		return( optionalLookupDefSchema );
	}

	@Override
	public void setOptionalLookupDefSchema( IBusModelSchemaDefObj value ) {
		if( rec == null ) {
			getRoleDefRec();
		}
		if( value != null ) {
			optionalLookupDefSchema = value;
			getRoleDefRec().setOptionalLookupDefSchema(value.getSchemaDefRec());
		}
		else {
			optionalLookupDefSchema = null;
			getRoleDefRec().setOptionalLookupDefSchema((IBusModelSchemaDef)null);
		}
		optionalLookupDefSchema = value;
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
		IBusModelRoleDef origRec = getOrigAsRoleDef().getRoleDefRec();
		IBusModelRoleDef myRec = getRoleDefRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IBusModelRoleDef origRec = getOrigAsRoleDef().getRoleDefRec();
		IBusModelRoleDef myRec = getRoleDefRec();
		myRec.set( origRec );
	}
}
