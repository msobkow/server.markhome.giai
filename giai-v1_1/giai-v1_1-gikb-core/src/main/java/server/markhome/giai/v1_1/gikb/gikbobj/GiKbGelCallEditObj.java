// Description: Java 25 edit object instance implementation for GiKb GelCall.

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

public class GiKbGelCallEditObj
	extends GiKbGelInstructionEditObj

	implements IGiKbGelCallEditObj
{
	protected IGiKbGelSequenceObj optionalParentSeqInst;
	protected IGiKbGelInstructionObj optionalLookupCallInst;
	protected IGiKbGelCallObj optionalLookupPrevInst;
	protected IGiKbGelCallObj optionalLookupNextInst;

	public GiKbGelCallEditObj( IGiKbGelCallObj argOrig ) {
		super( argOrig );
		optionalParentSeqInst = null;
		optionalLookupCallInst = null;
		optionalLookupPrevInst = null;
		optionalLookupNextInst = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getGelCallTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GelCall" );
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
		IGiKbGelCallObj retobj = getSchema().getGelCallTableObj().realiseGelCall( (IGiKbGelCallObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsGelCall().forget();
	}

	@Override
	public IGiKbGelInstructionObj create() {
		copyRecToOrig();
		IGiKbGelCallObj retobj = ((IGiKbSchemaObj)getOrigAsGelCall().getSchema()).getGelCallTableObj().createGelCall( getOrigAsGelCall() );
		if( retobj == getOrigAsGelCall() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbGelInstructionEditObj update() {
		getSchema().getGelCallTableObj().updateGelCall( (IGiKbGelCallObj)this );
		return( null );
	}

	@Override
	public GiKbGelInstructionEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getGelCallTableObj().deleteGelCall( getOrigAsGelCall() );
		return( null );
	}

	@Override
	public IGiKbGelCallTableObj getGelCallTable() {
		return( orig.getSchema().getGelCallTableObj() );
	}

	@Override
	public IGiKbGelCallEditObj getEditAsGelCall() {
		return( (IGiKbGelCallEditObj)this );
	}

	@Override
	public IGiKbGelCallObj getOrigAsGelCall() {
		return( (IGiKbGelCallObj)orig );
	}

	@Override
	public IGiKbGelInstruction getRec() {
		if( rec == null ) {
			rec = getOrigAsGelCall().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGelInstruction value ) {
		if( rec != value ) {
			super.setRec( value );
			optionalParentSeqInst = null;
			optionalLookupCallInst = null;
			optionalLookupPrevInst = null;
			optionalLookupNextInst = null;
		}
	}

	@Override
	public IGiKbGelCall getGelCallRec() {
		return( (IGiKbGelCall)getRec() );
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
	public Long getOptionalSeqInstTenantId() {
		return( getGelCallRec().getOptionalSeqInstTenantId() );
	}

	@Override
	public Long getOptionalSeqInstGelCacheId() {
		return( getGelCallRec().getOptionalSeqInstGelCacheId() );
	}

	@Override
	public Long getOptionalSeqInstId() {
		return( getGelCallRec().getOptionalSeqInstId() );
	}

	@Override
	public Long getOptionalCallInstTenantId() {
		return( getGelCallRec().getOptionalCallInstTenantId() );
	}

	@Override
	public Long getOptionalCallInstGelCacheId() {
		return( getGelCallRec().getOptionalCallInstGelCacheId() );
	}

	@Override
	public Long getOptionalCallInstId() {
		return( getGelCallRec().getOptionalCallInstId() );
	}

	@Override
	public Long getOptionalPrevInstTenantId() {
		return( getGelCallRec().getOptionalPrevInstTenantId() );
	}

	@Override
	public Long getOptionalPrevInstGelCacheId() {
		return( getGelCallRec().getOptionalPrevInstGelCacheId() );
	}

	@Override
	public Long getOptionalPrevInstGelInstId() {
		return( getGelCallRec().getOptionalPrevInstGelInstId() );
	}

	@Override
	public Long getOptionalNextInstTenantId() {
		return( getGelCallRec().getOptionalNextInstTenantId() );
	}

	@Override
	public Long getOptionalNextInstGelCacheId() {
		return( getGelCallRec().getOptionalNextInstGelCacheId() );
	}

	@Override
	public Long getOptionalNextInstGelInstId() {
		return( getGelCallRec().getOptionalNextInstGelInstId() );
	}

	@Override
	public IGiKbGelSequenceObj getOptionalParentSeqInst() {
		return( getOptionalParentSeqInst( false ) );
	}

	@Override
	public IGiKbGelSequenceObj getOptionalParentSeqInst( boolean forceRead ) {
		if( forceRead || ( optionalParentSeqInst == null ) ) {
			boolean anyMissing = false;
			if( getGelCallRec().getOptionalSeqInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelCallRec().getOptionalSeqInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelCallRec().getOptionalSeqInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelSequenceObj obj = ((IGiKbSchemaObj)getOrigAsGelCall().getSchema()).getGelSequenceTableObj().readGelSequenceByPIdx( getGelCallRec().getOptionalSeqInstTenantId(),
					getGelCallRec().getOptionalSeqInstGelCacheId(),
					getGelCallRec().getOptionalSeqInstId() );
				optionalParentSeqInst = obj;
			}
		}
		return( optionalParentSeqInst );
	}

	@Override
	public void setOptionalParentSeqInst( IGiKbGelSequenceObj value ) {
		if( rec == null ) {
			getGelCallRec();
		}
		if( value != null ) {
			optionalParentSeqInst = value;
			getGelCallRec().setOptionalParentSeqInst(value.getGelSequenceRec());
		}
		else {
			optionalParentSeqInst = null;
			getGelCallRec().setOptionalParentSeqInst((IGiKbGelSequence)null);
		}
		optionalParentSeqInst = value;
	}

	@Override
	public IGiKbGelInstructionObj getOptionalLookupCallInst() {
		return( getOptionalLookupCallInst( false ) );
	}

	@Override
	public IGiKbGelInstructionObj getOptionalLookupCallInst( boolean forceRead ) {
		if( forceRead || ( optionalLookupCallInst == null ) ) {
			boolean anyMissing = false;
			if( getGelCallRec().getOptionalCallInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelCallRec().getOptionalCallInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelCallRec().getOptionalCallInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelInstructionObj obj = ((IGiKbSchemaObj)getOrigAsGelCall().getSchema()).getGelInstructionTableObj().readGelInstructionByPIdx( getGelCallRec().getOptionalCallInstTenantId(),
					getGelCallRec().getOptionalCallInstGelCacheId(),
					getGelCallRec().getOptionalCallInstId() );
				optionalLookupCallInst = obj;
			}
		}
		return( optionalLookupCallInst );
	}

	@Override
	public void setOptionalLookupCallInst( IGiKbGelInstructionObj value ) {
		if( rec == null ) {
			getGelCallRec();
		}
		if( value != null ) {
			optionalLookupCallInst = value;
			getGelCallRec().setOptionalLookupCallInst(value.getGelInstructionRec());
		}
		else {
			optionalLookupCallInst = null;
			getGelCallRec().setOptionalLookupCallInst((IGiKbGelInstruction)null);
		}
		optionalLookupCallInst = value;
	}

	@Override
	public IGiKbGelCallObj getOptionalLookupPrevInst() {
		return( getOptionalLookupPrevInst( false ) );
	}

	@Override
	public IGiKbGelCallObj getOptionalLookupPrevInst( boolean forceRead ) {
		if( forceRead || ( optionalLookupPrevInst == null ) ) {
			boolean anyMissing = false;
			if( getGelCallRec().getOptionalPrevInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelCallRec().getOptionalPrevInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelCallRec().getOptionalPrevInstGelInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelCallObj obj = ((IGiKbSchemaObj)getOrigAsGelCall().getSchema()).getGelCallTableObj().readGelCallByPIdx( getGelCallRec().getOptionalPrevInstTenantId(),
					getGelCallRec().getOptionalPrevInstGelCacheId(),
					getGelCallRec().getOptionalPrevInstGelInstId() );
				optionalLookupPrevInst = obj;
			}
		}
		return( optionalLookupPrevInst );
	}

	@Override
	public void setOptionalLookupPrevInst( IGiKbGelCallObj value ) {
		if( rec == null ) {
			getGelCallRec();
		}
		if( value != null ) {
			optionalLookupPrevInst = value;
			getGelCallRec().setOptionalLookupPrevInst(value.getGelCallRec());
		}
		else {
			optionalLookupPrevInst = null;
			getGelCallRec().setOptionalLookupPrevInst((IGiKbGelCall)null);
		}
		optionalLookupPrevInst = value;
	}

	@Override
	public IGiKbGelCallObj getOptionalLookupNextInst() {
		return( getOptionalLookupNextInst( false ) );
	}

	@Override
	public IGiKbGelCallObj getOptionalLookupNextInst( boolean forceRead ) {
		if( forceRead || ( optionalLookupNextInst == null ) ) {
			boolean anyMissing = false;
			if( getGelCallRec().getOptionalNextInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelCallRec().getOptionalNextInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelCallRec().getOptionalNextInstGelInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelCallObj obj = ((IGiKbSchemaObj)getOrigAsGelCall().getSchema()).getGelCallTableObj().readGelCallByPIdx( getGelCallRec().getOptionalNextInstTenantId(),
					getGelCallRec().getOptionalNextInstGelCacheId(),
					getGelCallRec().getOptionalNextInstGelInstId() );
				optionalLookupNextInst = obj;
			}
		}
		return( optionalLookupNextInst );
	}

	@Override
	public void setOptionalLookupNextInst( IGiKbGelCallObj value ) {
		if( rec == null ) {
			getGelCallRec();
		}
		if( value != null ) {
			optionalLookupNextInst = value;
			getGelCallRec().setOptionalLookupNextInst(value.getGelCallRec());
		}
		else {
			optionalLookupNextInst = null;
			getGelCallRec().setOptionalLookupNextInst((IGiKbGelCall)null);
		}
		optionalLookupNextInst = value;
	}

	@Override
	public void copyRecToOrig() {
		IGiKbGelCall origRec = getOrigAsGelCall().getGelCallRec();
		IGiKbGelCall myRec = getGelCallRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbGelCall origRec = getOrigAsGelCall().getGelCallRec();
		IGiKbGelCall myRec = getGelCallRec();
		myRec.set( origRec );
	}
}
