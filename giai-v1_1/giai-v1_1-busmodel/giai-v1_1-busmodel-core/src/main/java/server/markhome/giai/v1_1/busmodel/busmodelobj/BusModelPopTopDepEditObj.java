// Description: Java 25 edit object instance implementation for BusModel PopTopDep.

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

public class BusModelPopTopDepEditObj
	extends BusModelPopDepEditObj

	implements IBusModelPopTopDepEditObj
{
	protected IBusModelRelationObj requiredContainerContRelation;
	protected List<IBusModelPopSubDep1Obj> optionalComponentsPopDep;

	public BusModelPopTopDepEditObj( IBusModelPopTopDepObj argOrig ) {
		super( argOrig );
		requiredContainerContRelation = null;
	}

	@Override
	public int getClassCode() {
		return( ((IBusModelSchemaObj)orig.getSchema()).getPopTopDepTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "PopTopDep" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IBusModelRelationObj scope = getRequiredContainerContRelation();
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
		// We realise this so that it's record will get copied to orig during realization
		IBusModelPopTopDepObj retobj = getSchema().getPopTopDepTableObj().realisePopTopDep( (IBusModelPopTopDepObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsPopTopDep().forget();
	}

	@Override
	public IBusModelScopeObj create() {
		copyRecToOrig();
		IBusModelPopTopDepObj retobj = ((IBusModelSchemaObj)getOrigAsPopTopDep().getSchema()).getPopTopDepTableObj().createPopTopDep( getOrigAsPopTopDep() );
		if( retobj == getOrigAsPopTopDep() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public BusModelScopeEditObj update() {
		getSchema().getPopTopDepTableObj().updatePopTopDep( (IBusModelPopTopDepObj)this );
		return( null );
	}

	@Override
	public BusModelScopeEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getPopTopDepTableObj().deletePopTopDep( getOrigAsPopTopDep() );
		return( null );
	}

	@Override
	public IBusModelPopTopDepTableObj getPopTopDepTable() {
		return( orig.getSchema().getPopTopDepTableObj() );
	}

	@Override
	public IBusModelPopTopDepEditObj getEditAsPopTopDep() {
		return( (IBusModelPopTopDepEditObj)this );
	}

	@Override
	public IBusModelPopTopDepObj getOrigAsPopTopDep() {
		return( (IBusModelPopTopDepObj)orig );
	}

	@Override
	public IBusModelScope getRec() {
		if( rec == null ) {
			rec = getOrigAsPopTopDep().getSchema().getBusModelBackingStore().getBusModelFactory().getFactoryPopTopDep().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IBusModelScope value ) {
		if( rec != value ) {
			super.setRec( value );
			requiredContainerContRelation = null;
		}
	}

	@Override
	public IBusModelPopTopDep getPopTopDepRec() {
		return( (IBusModelPopTopDep)getRec() );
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
	public ICFKeyHash256 getRequiredContRelationId() {
		return( getPopTopDepRec().getRequiredContRelationId() );
	}

	@Override
	public String getRequiredName() {
		return( getPopTopDepRec().getRequiredName() );
	}

	@Override
	public void setRequiredName( String value ) {
		if( getPopTopDepRec().getRequiredName() != value ) {
			getPopTopDepRec().setRequiredName( value );
		}
	}

	@Override
	public IBusModelRelationObj getRequiredContainerContRelation() {
		return( getRequiredContainerContRelation( false ) );
	}

	@Override
	public IBusModelRelationObj getRequiredContainerContRelation( boolean forceRead ) {
		if( forceRead || ( requiredContainerContRelation == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IBusModelRelationObj obj = ((IBusModelSchemaObj)getOrigAsPopTopDep().getSchema()).getRelationTableObj().readRelationByIdIdx( getPopTopDepRec().getRequiredContRelationId() );
				requiredContainerContRelation = obj;
				if( obj != null ) {
					requiredContainerContRelation = obj;
				}
			}
		}
		return( requiredContainerContRelation );
	}

	@Override
	public void setRequiredContainerContRelation( IBusModelRelationObj value ) {
		if( rec == null ) {
			getPopTopDepRec();
		}
		if( value != null ) {
			requiredContainerContRelation = value;
			getPopTopDepRec().setRequiredContainerContRelation(value.getRelationRec());
		}
		requiredContainerContRelation = value;
	}

	@Override
	public List<IBusModelPopSubDep1Obj> getOptionalComponentsPopDep() {
		List<IBusModelPopSubDep1Obj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getPopSubDep1TableObj().readPopSubDep1ByPopTopDepIdx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelPopSubDep1Obj> getOptionalComponentsPopDep( boolean forceRead ) {
		List<IBusModelPopSubDep1Obj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getPopSubDep1TableObj().readPopSubDep1ByPopTopDepIdx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public void copyRecToOrig() {
		IBusModelPopTopDep origRec = getOrigAsPopTopDep().getPopTopDepRec();
		IBusModelPopTopDep myRec = getPopTopDepRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IBusModelPopTopDep origRec = getOrigAsPopTopDep().getPopTopDepRec();
		IBusModelPopTopDep myRec = getPopTopDepRec();
		myRec.set( origRec );
	}
}
