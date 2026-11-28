// Description: Java 25 edit object instance implementation for BusModel IndexTweak.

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

public class BusModelIndexTweakEditObj
	extends BusModelTweakEditObj

	implements IBusModelIndexTweakEditObj
{
	protected IBusModelIndexObj requiredContainerIndexDef;

	public BusModelIndexTweakEditObj( IBusModelIndexTweakObj argOrig ) {
		super( argOrig );
		requiredContainerIndexDef = null;
	}

	@Override
	public int getClassCode() {
		return( ((IBusModelSchemaObj)orig.getSchema()).getIndexTweakTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "IndexTweak" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IBusModelIndexObj scope = getRequiredContainerIndexDef();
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
		IBusModelIndexTweakObj retobj = getSchema().getIndexTweakTableObj().realiseIndexTweak( (IBusModelIndexTweakObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsIndexTweak().forget();
	}

	@Override
	public IBusModelTweakObj create() {
		copyRecToOrig();
		IBusModelIndexTweakObj retobj = ((IBusModelSchemaObj)getOrigAsIndexTweak().getSchema()).getIndexTweakTableObj().createIndexTweak( getOrigAsIndexTweak() );
		if( retobj == getOrigAsIndexTweak() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public BusModelTweakEditObj update() {
		getSchema().getIndexTweakTableObj().updateIndexTweak( (IBusModelIndexTweakObj)this );
		return( null );
	}

	@Override
	public BusModelTweakEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getIndexTweakTableObj().deleteIndexTweak( getOrigAsIndexTweak() );
		return( null );
	}

	@Override
	public IBusModelIndexTweakTableObj getIndexTweakTable() {
		return( orig.getSchema().getIndexTweakTableObj() );
	}

	@Override
	public IBusModelIndexTweakEditObj getEditAsIndexTweak() {
		return( (IBusModelIndexTweakEditObj)this );
	}

	@Override
	public IBusModelIndexTweakObj getOrigAsIndexTweak() {
		return( (IBusModelIndexTweakObj)orig );
	}

	@Override
	public IBusModelTweak getRec() {
		if( rec == null ) {
			rec = getOrigAsIndexTweak().getSchema().getBusModelBackingStore().getBusModelFactory().getFactoryIndexTweak().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IBusModelTweak value ) {
		if( rec != value ) {
			super.setRec( value );
			requiredContainerIndexDef = null;
		}
	}

	@Override
	public IBusModelIndexTweak getIndexTweakRec() {
		return( (IBusModelIndexTweak)getRec() );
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
	public ICFKeyHash256 getRequiredIndexId() {
		return( getIndexTweakRec().getRequiredIndexId() );
	}

	@Override
	public void setRequiredContainerScopeDef( IBusModelScopeObj value ) {
		final String S_ProcName = "BusModelIndexTweakEditObj.setRequiredContainerScopeDef() ";
		if( value == null ) {
			setRequiredContainerIndexDef( null );
		}
		else if( ! ( value instanceof IBusModelIndexObj ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRequiredContainerScopeDef",
				"value",
				value,
				"IBusModelIndexObj" );
		}
		else {
			setRequiredContainerIndexDef( (IBusModelIndexObj)value );
		}
	}

	@Override
	public IBusModelIndexObj getRequiredContainerIndexDef() {
		return( getRequiredContainerIndexDef( false ) );
	}

	@Override
	public IBusModelIndexObj getRequiredContainerIndexDef( boolean forceRead ) {
		if( forceRead || ( requiredContainerIndexDef == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				IBusModelIndexObj obj = ((IBusModelSchemaObj)getOrigAsIndexTweak().getSchema()).getIndexTableObj().readIndexByIdIdx( getIndexTweakRec().getRequiredIndexId() );
				requiredContainerIndexDef = obj;
				if( obj != null ) {
					requiredContainerIndexDef = obj;
				}
			}
		}
		return( requiredContainerIndexDef );
	}

	@Override
	public void setRequiredContainerIndexDef( IBusModelIndexObj value ) {
		if( rec == null ) {
			getIndexTweakRec();
		}
		if( value != null ) {
			requiredContainerIndexDef = value;
			getIndexTweakRec().setRequiredContainerIndexDef(value.getIndexRec());
		}
		requiredContainerIndexDef = value;
			super.setRequiredContainerScopeDef( value );
	}

	@Override
	public void copyRecToOrig() {
		IBusModelIndexTweak origRec = getOrigAsIndexTweak().getIndexTweakRec();
		IBusModelIndexTweak myRec = getIndexTweakRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IBusModelIndexTweak origRec = getOrigAsIndexTweak().getIndexTweakRec();
		IBusModelIndexTweak myRec = getIndexTweakRec();
		myRec.set( origRec );
	}
}
