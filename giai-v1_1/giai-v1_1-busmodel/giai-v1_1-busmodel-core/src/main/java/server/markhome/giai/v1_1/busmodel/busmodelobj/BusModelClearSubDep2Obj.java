// Description: Java 25 base object instance implementation for ClearSubDep2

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

package server.markhome.giai.v1_1.busmodel.busmodelobj;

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

public class BusModelClearSubDep2Obj
	extends BusModelClearDepObj
	implements IBusModelClearSubDep2Obj
{
	protected IBusModelClearSubDep1Obj requiredContainerClearSubDep1;
	protected List<IBusModelClearSubDep3Obj> optionalComponentsClearDep;

	public BusModelClearSubDep2Obj() {
		super();
		requiredContainerClearSubDep1 = null;
	}

	public BusModelClearSubDep2Obj( IBusModelSchemaObj argSchema ) {
		super( argSchema );
		requiredContainerClearSubDep1 = null;
	}

	@Override
	public int getClassCode() {
		return( ((IBusModelSchemaObj)schema).getClearSubDep2TableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "ClearSubDep2" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IBusModelClearSubDep1Obj scope = getRequiredContainerClearSubDep1();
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
	public IBusModelScopeObj realise() {
		IBusModelClearSubDep2Obj retobj = ((IBusModelSchemaObj)getSchema()).getClearSubDep2TableObj().realiseClearSubDep2(
			(IBusModelClearSubDep2Obj)this );
		return( (IBusModelScopeObj)retobj );
	}

	@Override
	public void forget() {
		((IBusModelSchemaObj)getSchema()).getClearSubDep2TableObj().reallyDeepDisposeClearSubDep2( (IBusModelClearSubDep2Obj)this );
	}

	@Override
	public IBusModelScopeObj read() {
		IBusModelClearSubDep2Obj retobj = ((IBusModelSchemaObj)getSchema()).getClearSubDep2TableObj().readClearSubDep2ByIdIdx( getPKey(), false );
		return( (IBusModelScopeObj)retobj );
	}

	@Override
	public IBusModelScopeObj read( boolean forceRead ) {
		IBusModelClearSubDep2Obj retobj = ((IBusModelSchemaObj)getSchema()).getClearSubDep2TableObj().readClearSubDep2ByIdIdx( getPKey(), forceRead );
		return( (IBusModelScopeObj)retobj );
	}

	@Override
	public IBusModelClearSubDep2TableObj getClearSubDep2Table() {
		return( ((IBusModelSchemaObj)getSchema()).getClearSubDep2TableObj() );
	}

	@Override
	public IBusModelScope getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getBusModelBackingStore().getBusModelFactory().getFactoryClearSubDep2().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getBusModelBackingStore().getTableClearSubDep2().readDerivedByIdIdx( ((IBusModelSchemaObj)getSchema()).getAuthorization(),
						getPKey() );
				if( rec != null ) {
					copyRecToPKey();
				}
			}
		}
		return( rec );
	}

	@Override
	public void setRec( IBusModelScope value ) {
		if( ! ( ( value == null ) || ! ( value instanceof IBusModelClearSubDep2 ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"BusModelClearSubDep2Rec" );
		}
		rec = value;
		copyRecToPKey();
		requiredOwnerTenant = null;
		requiredLookupRelation = null;
		optionalLookupDefSchema = null;
		requiredContainerClearSubDep1 = null;
	}

	@Override
	public IBusModelClearSubDep2 getClearSubDep2Rec() {
		return( (IBusModelClearSubDep2)getRec() );
	}

	@Override
	public IBusModelScopeEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IBusModelClearSubDep2Obj lockobj;
		if( getIsNew() ) {
			lockobj = (IBusModelClearSubDep2Obj)this;
		}
		else {
			lockobj = ((IBusModelSchemaObj)getSchema()).getClearSubDep2TableObj().lockClearSubDep2( getPKey() );
		}
		edit = ((IBusModelSchemaObj)getSchema()).getClearSubDep2TableObj().newEditInstance( lockobj );
		return( (IBusModelScopeEditObj)edit );
	}

	@Override
	public IBusModelClearSubDep2EditObj getEditAsClearSubDep2() {
		return( (IBusModelClearSubDep2EditObj)edit );
	}

	@Override
	public ISecureSecUserObj getCreatedBy() {
		if( createdBy == null ) {
			IBusModelScope rec = getRec();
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
			IBusModelScope rec = getRec();
			updatedBy = ((IBusModelSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( rec.getUpdatedByUserId() );
		}
		return( updatedBy );
	}

	@Override
	public LocalDateTime getUpdatedAt() {
		return( getRec().getUpdatedAt() );
	}

	@Override
	public ICFKeyHash256 getRequiredId() {
		return( getPKey() );
	}

	@Override
	public IBusModelClearSubDep1Obj getRequiredContainerClearSubDep1() {
		return( getRequiredContainerClearSubDep1( false ) );
	}

	@Override
	public IBusModelClearSubDep1Obj getRequiredContainerClearSubDep1( boolean forceRead ) {
		if( ( requiredContainerClearSubDep1 == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredContainerClearSubDep1 = ((IBusModelSchemaObj)getSchema()).getClearSubDep1TableObj().readClearSubDep1ByIdIdx( getClearSubDep2Rec().getRequiredClearSubDep1Id(), forceRead );
			}
		}
		return( requiredContainerClearSubDep1 );
	}

	@Override
	public List<IBusModelClearSubDep3Obj> getOptionalComponentsClearDep() {
		List<IBusModelClearSubDep3Obj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getClearSubDep3TableObj().readClearSubDep3ByClearSubDep2Idx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelClearSubDep3Obj> getOptionalComponentsClearDep( boolean forceRead ) {
		List<IBusModelClearSubDep3Obj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getClearSubDep3TableObj().readClearSubDep3ByClearSubDep2Idx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public ICFKeyHash256 getRequiredClearSubDep1Id() {
		return( getClearSubDep2Rec().getRequiredClearSubDep1Id() );
	}

	@Override
	public String getRequiredName() {
		return( getClearSubDep2Rec().getRequiredName() );
	}
}
