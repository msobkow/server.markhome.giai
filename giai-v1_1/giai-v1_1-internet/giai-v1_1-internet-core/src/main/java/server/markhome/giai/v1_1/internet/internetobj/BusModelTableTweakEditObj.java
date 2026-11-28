// Description: Java 25 edit object instance implementation for BusModel TableTweak.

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

public class BusModelTableTweakEditObj
	extends BusModelTweakEditObj

	implements IBusModelTableTweakEditObj
{
	protected IBusModelTableObj requiredContainerTableDef;

	public BusModelTableTweakEditObj( IBusModelTableTweakObj argOrig ) {
		super( argOrig );
		requiredContainerTableDef = null;
	}

	@Override
	public int getClassCode() {
		return( ((IBusModelSchemaObj)orig.getSchema()).getTableTweakTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "TableTweak" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IBusModelTableObj scope = getRequiredContainerTableDef();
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
	public IBusModelTweakObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IBusModelTableTweakObj retobj = getSchema().getTableTweakTableObj().realiseTableTweak( (IBusModelTableTweakObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsTableTweak().forget();
	}

	@Override
	public IBusModelTweakObj create() {
		copyRecToOrig();
		IBusModelTableTweakObj retobj = ((IBusModelSchemaObj)getOrigAsTableTweak().getSchema()).getTableTweakTableObj().createTableTweak( getOrigAsTableTweak() );
		if( retobj == getOrigAsTableTweak() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public BusModelTweakEditObj update() {
		getSchema().getTableTweakTableObj().updateTableTweak( (IBusModelTableTweakObj)this );
		return( null );
	}

	@Override
	public BusModelTweakEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getTableTweakTableObj().deleteTableTweak( getOrigAsTableTweak() );
		return( null );
	}

	@Override
	public IBusModelTableTweakTableObj getTableTweakTable() {
		return( orig.getSchema().getTableTweakTableObj() );
	}

	@Override
	public IBusModelTableTweakEditObj getEditAsTableTweak() {
		return( (IBusModelTableTweakEditObj)this );
	}

	@Override
	public IBusModelTableTweakObj getOrigAsTableTweak() {
		return( (IBusModelTableTweakObj)orig );
	}

	@Override
	public IBusModelTweak getRec() {
		if( rec == null ) {
			rec = getOrigAsTableTweak().getSchema().getBusModelBackingStore().getBusModelFactory().getFactoryTableTweak().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IBusModelTweak value ) {
		if( rec != value ) {
			super.setRec( value );
			requiredContainerTableDef = null;
		}
	}

	@Override
	public IBusModelTableTweak getTableTweakRec() {
		return( (IBusModelTableTweak)getRec() );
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
	public ICFKeyHash256 getRequiredTableId() {
		return( getTableTweakRec().getRequiredTableId() );
	}

	@Override
	public void setRequiredContainerScopeDef( IBusModelScopeObj value ) {
		final String S_ProcName = "BusModelTableTweakEditObj.setRequiredContainerScopeDef() ";
		if( value == null ) {
			setRequiredContainerTableDef( null );
		}
		else if( ! ( value instanceof IBusModelTableObj ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRequiredContainerScopeDef",
				"value",
				value,
				"IBusModelTableObj" );
		}
		else {
			setRequiredContainerTableDef( (IBusModelTableObj)value );
		}
	}

	@Override
	public IBusModelTableObj getRequiredContainerTableDef() {
		return( getRequiredContainerTableDef( false ) );
	}

	@Override
	public IBusModelTableObj getRequiredContainerTableDef( boolean forceRead ) {
		if( forceRead || ( requiredContainerTableDef == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IBusModelTableObj obj = ((IBusModelSchemaObj)getOrigAsTableTweak().getSchema()).getTableTableObj().readTableByIdIdx( getTableTweakRec().getRequiredTableId() );
				requiredContainerTableDef = obj;
				if( obj != null ) {
					requiredContainerTableDef = obj;
				}
			}
		}
		return( requiredContainerTableDef );
	}

	@Override
	public void setRequiredContainerTableDef( IBusModelTableObj value ) {
		if( rec == null ) {
			getTableTweakRec();
		}
		if( value != null ) {
			requiredContainerTableDef = value;
			getTableTweakRec().setRequiredContainerTableDef(value.getTableRec());
		}
		requiredContainerTableDef = value;
			super.setRequiredContainerScopeDef( value );
	}

	@Override
	public void copyRecToOrig() {
		IBusModelTableTweak origRec = getOrigAsTableTweak().getTableTweakRec();
		IBusModelTableTweak myRec = getTableTweakRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IBusModelTableTweak origRec = getOrigAsTableTweak().getTableTweakRec();
		IBusModelTableTweak myRec = getTableTweakRec();
		myRec.set( origRec );
	}
}
