// Description: Java 25 edit object instance implementation for GiKb GelSequence.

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

public class GiKbGelSequenceEditObj
	extends GiKbGelInstructionEditObj

	implements IGiKbGelSequenceEditObj
{
	protected List<IGiKbGelCallObj> optionalChildrenCalls;
	protected IGiKbGelCallObj optionalLookupFirstInst;
	protected IGiKbGelCallObj optionalLookupLastInst;

	public GiKbGelSequenceEditObj( IGiKbGelSequenceObj argOrig ) {
		super( argOrig );
		optionalLookupFirstInst = null;
		optionalLookupLastInst = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getGelSequenceTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GelSequence" );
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
		IGiKbGelSequenceObj retobj = getSchema().getGelSequenceTableObj().realiseGelSequence( (IGiKbGelSequenceObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsGelSequence().forget();
	}

	@Override
	public IGiKbGelInstructionObj create() {
		copyRecToOrig();
		IGiKbGelSequenceObj retobj = ((IGiKbSchemaObj)getOrigAsGelSequence().getSchema()).getGelSequenceTableObj().createGelSequence( getOrigAsGelSequence() );
		if( retobj == getOrigAsGelSequence() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbGelInstructionEditObj update() {
		getSchema().getGelSequenceTableObj().updateGelSequence( (IGiKbGelSequenceObj)this );
		return( null );
	}

	@Override
	public GiKbGelInstructionEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getGelSequenceTableObj().deleteGelSequence( getOrigAsGelSequence() );
		return( null );
	}

	@Override
	public IGiKbGelSequenceTableObj getGelSequenceTable() {
		return( orig.getSchema().getGelSequenceTableObj() );
	}

	@Override
	public IGiKbGelSequenceEditObj getEditAsGelSequence() {
		return( (IGiKbGelSequenceEditObj)this );
	}

	@Override
	public IGiKbGelSequenceObj getOrigAsGelSequence() {
		return( (IGiKbGelSequenceObj)orig );
	}

	@Override
	public IGiKbGelInstruction getRec() {
		if( rec == null ) {
			rec = getOrigAsGelSequence().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelSequence().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGelInstruction value ) {
		if( rec != value ) {
			super.setRec( value );
			optionalLookupFirstInst = null;
			optionalLookupLastInst = null;
		}
	}

	@Override
	public IGiKbGelSequence getGelSequenceRec() {
		return( (IGiKbGelSequence)getRec() );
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
	public Long getOptionalFirstInstTenantId() {
		return( getGelSequenceRec().getOptionalFirstInstTenantId() );
	}

	@Override
	public Long getOptionalFirstInstGelCacheId() {
		return( getGelSequenceRec().getOptionalFirstInstGelCacheId() );
	}

	@Override
	public Long getOptionalFirstInstId() {
		return( getGelSequenceRec().getOptionalFirstInstId() );
	}

	@Override
	public Long getOptionalLastInstTenantId() {
		return( getGelSequenceRec().getOptionalLastInstTenantId() );
	}

	@Override
	public Long getOptionalLastInstGelCacheId() {
		return( getGelSequenceRec().getOptionalLastInstGelCacheId() );
	}

	@Override
	public Long getOptionalLastInstId() {
		return( getGelSequenceRec().getOptionalLastInstId() );
	}

	@Override
	public List<IGiKbGelCallObj> getOptionalChildrenCalls() {
		List<IGiKbGelCallObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getGelCallTableObj().readGelCallBySeqIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbGelCallObj> getOptionalChildrenCalls( boolean forceRead ) {
		List<IGiKbGelCallObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getGelCallTableObj().readGelCallBySeqIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(),
			forceRead );
		return( retval );
	}

	@Override
	public IGiKbGelCallObj getOptionalLookupFirstInst() {
		return( getOptionalLookupFirstInst( false ) );
	}

	@Override
	public IGiKbGelCallObj getOptionalLookupFirstInst( boolean forceRead ) {
		if( forceRead || ( optionalLookupFirstInst == null ) ) {
			boolean anyMissing = false;
			if( getGelSequenceRec().getOptionalFirstInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelSequenceRec().getOptionalFirstInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelSequenceRec().getOptionalFirstInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelCallObj obj = ((IGiKbSchemaObj)getOrigAsGelSequence().getSchema()).getGelCallTableObj().readGelCallByPIdx( getGelSequenceRec().getOptionalFirstInstTenantId(),
					getGelSequenceRec().getOptionalFirstInstGelCacheId(),
					getGelSequenceRec().getOptionalFirstInstId() );
				optionalLookupFirstInst = obj;
			}
		}
		return( optionalLookupFirstInst );
	}

	@Override
	public void setOptionalLookupFirstInst( IGiKbGelCallObj value ) {
		if( rec == null ) {
			getGelSequenceRec();
		}
		if( value != null ) {
			optionalLookupFirstInst = value;
			getGelSequenceRec().setOptionalLookupFirstInst(value.getGelCallRec());
		}
		else {
			optionalLookupFirstInst = null;
			getGelSequenceRec().setOptionalLookupFirstInst((IGiKbGelCall)null);
		}
		optionalLookupFirstInst = value;
	}

	@Override
	public IGiKbGelCallObj getOptionalLookupLastInst() {
		return( getOptionalLookupLastInst( false ) );
	}

	@Override
	public IGiKbGelCallObj getOptionalLookupLastInst( boolean forceRead ) {
		if( forceRead || ( optionalLookupLastInst == null ) ) {
			boolean anyMissing = false;
			if( getGelSequenceRec().getOptionalLastInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelSequenceRec().getOptionalLastInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelSequenceRec().getOptionalLastInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelCallObj obj = ((IGiKbSchemaObj)getOrigAsGelSequence().getSchema()).getGelCallTableObj().readGelCallByPIdx( getGelSequenceRec().getOptionalLastInstTenantId(),
					getGelSequenceRec().getOptionalLastInstGelCacheId(),
					getGelSequenceRec().getOptionalLastInstId() );
				optionalLookupLastInst = obj;
			}
		}
		return( optionalLookupLastInst );
	}

	@Override
	public void setOptionalLookupLastInst( IGiKbGelCallObj value ) {
		if( rec == null ) {
			getGelSequenceRec();
		}
		if( value != null ) {
			optionalLookupLastInst = value;
			getGelSequenceRec().setOptionalLookupLastInst(value.getGelCallRec());
		}
		else {
			optionalLookupLastInst = null;
			getGelSequenceRec().setOptionalLookupLastInst((IGiKbGelCall)null);
		}
		optionalLookupLastInst = value;
	}

	@Override
	public void copyRecToOrig() {
		IGiKbGelSequence origRec = getOrigAsGelSequence().getGelSequenceRec();
		IGiKbGelSequence myRec = getGelSequenceRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbGelSequence origRec = getOrigAsGelSequence().getGelSequenceRec();
		IGiKbGelSequence myRec = getGelSequenceRec();
		myRec.set( origRec );
	}
}
