// Description: Java 25 edit object instance implementation for GiKb GelConstrain.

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

public class GiKbGelConstrainEditObj
	extends GiKbGelInstructionEditObj

	implements IGiKbGelConstrainEditObj
{
	protected IGiKbGelInstructionObj optionalLookupRemainder;

	public GiKbGelConstrainEditObj( IGiKbGelConstrainObj argOrig ) {
		super( argOrig );
		optionalLookupRemainder = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getGelConstrainTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GelConstrain" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( super.getObjScope() );
	}

	@Override
	public String getObjName() {
		String objName;
		long val = rec.getRequiredGelInstId();
		objName = Long.toString( val );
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
	public IGiKbGelInstructionObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IGiKbGelConstrainObj retobj = getSchema().getGelConstrainTableObj().realiseGelConstrain( (IGiKbGelConstrainObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsGelConstrain().forget();
	}

	@Override
	public IGiKbGelInstructionObj create() {
		copyRecToOrig();
		IGiKbGelConstrainObj retobj = ((IGiKbSchemaObj)getOrigAsGelConstrain().getSchema()).getGelConstrainTableObj().createGelConstrain( getOrigAsGelConstrain() );
		if( retobj == getOrigAsGelConstrain() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbGelInstructionEditObj update() {
		getSchema().getGelConstrainTableObj().updateGelConstrain( (IGiKbGelConstrainObj)this );
		return( null );
	}

	@Override
	public GiKbGelInstructionEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getGelConstrainTableObj().deleteGelConstrain( getOrigAsGelConstrain() );
		return( null );
	}

	@Override
	public IGiKbGelConstrainTableObj getGelConstrainTable() {
		return( orig.getSchema().getGelConstrainTableObj() );
	}

	@Override
	public IGiKbGelConstrainEditObj getEditAsGelConstrain() {
		return( (IGiKbGelConstrainEditObj)this );
	}

	@Override
	public IGiKbGelConstrainObj getOrigAsGelConstrain() {
		return( (IGiKbGelConstrainObj)orig );
	}

	@Override
	public IGiKbGelInstruction getRec() {
		if( rec == null ) {
			rec = getOrigAsGelConstrain().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelConstrain().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGelInstruction value ) {
		if( rec != value ) {
			super.setRec( value );
			optionalLookupRemainder = null;
		}
	}

	@Override
	public IGiKbGelConstrain getGelConstrainRec() {
		return( (IGiKbGelConstrain)getRec() );
	}

	@Override
	public long getRequiredTenantId() {
		return( getPKey().getRequiredTenantId() );
	}

	@Override
	public long getRequiredGelCacheId() {
		return( getPKey().getRequiredGelCacheId() );
	}

	@Override
	public long getRequiredGelInstId() {
		return( getPKey().getRequiredGelInstId() );
	}

	@Override
	public void setRequiredGelInstId(long value) {
		if ((getPKey().getRequiredGelInstId() != value ) || ( getGelInstructionRec().getRequiredGelInstId() != value )) {
			getPKey().setRequiredGelInstId(value);
			getGelInstructionRec().setRequiredGelInstId( value );
		}
	}

	@Override
	public Long getOptionalHardConstraint() {
		return( getGelConstrainRec().getOptionalHardConstraint() );
	}

	@Override
	public void setOptionalHardConstraint( Long value ) {
		if( getGelConstrainRec().getOptionalHardConstraint() != value ) {
			getGelConstrainRec().setOptionalHardConstraint( value );
		}
	}

	@Override
	public String getOptionalConstrainingName() {
		return( getGelConstrainRec().getOptionalConstrainingName() );
	}

	@Override
	public void setOptionalConstrainingName( String value ) {
		if( getGelConstrainRec().getOptionalConstrainingName() != value ) {
			getGelConstrainRec().setOptionalConstrainingName( value );
		}
	}

	@Override
	public Long getOptionalRemainderTenantId() {
		return( getGelConstrainRec().getOptionalRemainderTenantId() );
	}

	@Override
	public long getRequiredRemainderGelCacheId() {
		return( getGelConstrainRec().getRequiredRemainderGelCacheId() );
	}

	@Override
	public Long getOptionalRemainderInstId() {
		return( getGelConstrainRec().getOptionalRemainderInstId() );
	}

	@Override
	public IGiKbGelInstructionObj getOptionalLookupRemainder() {
		return( getOptionalLookupRemainder( false ) );
	}

	@Override
	public IGiKbGelInstructionObj getOptionalLookupRemainder( boolean forceRead ) {
		if( forceRead || ( optionalLookupRemainder == null ) ) {
			boolean anyMissing = false;
			if( getGelConstrainRec().getOptionalRemainderTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelConstrainRec().getOptionalRemainderInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelInstructionObj obj = ((IGiKbSchemaObj)getOrigAsGelConstrain().getSchema()).getGelInstructionTableObj().readGelInstructionByPIdx( getGelConstrainRec().getOptionalRemainderTenantId(),
					getGelConstrainRec().getRequiredRemainderGelCacheId(),
					getGelConstrainRec().getOptionalRemainderInstId() );
				optionalLookupRemainder = obj;
			}
		}
		return( optionalLookupRemainder );
	}

	@Override
	public void setOptionalLookupRemainder( IGiKbGelInstructionObj value ) {
		if( rec == null ) {
			getGelConstrainRec();
		}
		if( value != null ) {
			optionalLookupRemainder = value;
			getGelConstrainRec().setOptionalLookupRemainder(value.getGelInstructionRec());
		}
		else {
			optionalLookupRemainder = null;
			getGelConstrainRec().setOptionalLookupRemainder((IGiKbGelInstruction)null);
		}
		optionalLookupRemainder = value;
	}

	@Override
	public void copyRecToOrig() {
		IGiKbGelConstrain origRec = getOrigAsGelConstrain().getGelConstrainRec();
		IGiKbGelConstrain myRec = getGelConstrainRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbGelConstrain origRec = getOrigAsGelConstrain().getGelConstrainRec();
		IGiKbGelConstrain myRec = getGelConstrainRec();
		myRec.set( origRec );
	}
}
