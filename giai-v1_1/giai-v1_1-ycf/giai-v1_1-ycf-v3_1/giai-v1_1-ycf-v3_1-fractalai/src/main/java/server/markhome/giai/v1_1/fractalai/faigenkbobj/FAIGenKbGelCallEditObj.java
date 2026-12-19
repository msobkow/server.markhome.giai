/*
 *	server.markhome.giai.v1_1.ycf - Guided Intelligence Architecture Implementation Yorkton Code Fractal 1.1.42
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI Yorkton Code Fractal 1.1.42 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients.  This code base is a direct copy and refactor
 *	pass of the Alpha 20 202611290000 code that was released for Yorkton Code Fractal 2.13.42-alpha20-202611290000; only the names of the packages, directories,
 *	licensing, and virtually everything else has changed, but the essence of how the Fractal operates and provides its functionality is unchanged.  Once this version
 *	successfully runs the knowledge base and models for the GiAI 1.1 systems, Alpha 21 will be released based on this variant of the code, and the code under
 *	The github repository git://github.com/msobkow/server.markhome.giai.giaiycf will be decommissioned and no longer included in the line and source counts for
 *	the project.
 *
 *	The old 2.13 foundation library CFLib and its sub-packages becomes the foundation of the giai-v1_1-ycf-core Service interfaces and implementations; they are
 *	Licensed under the GNU Librery General Public License, Version 3.0 or later, or under a Commercial License purchased from Mark Stephen Sobkow by contacting
 *	him at mark.sobkow@gmai.com negotiating terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian
 *	legal currency transfer facilities, and receive your customized Commercial License granting permission to extend and enhance the GNU Library GPL 3.0 or
 *	later and GNU GPL 3.0 or later licensed code base.
 *
 *	Most other GiAI code is licensed under the GNU General Public License, Version 3.0 or later, or under a Commercial License purchesed from Mark Sobkow
 *	as described above, with the sole exception of the GiAISecure and GiAIInterNet Schema Definitions and their fractal and hand-written implementations,
 *	which are Licensed under the Apache 2.0 License, as they are used to form the foundations for code used to secure end development applications and systems
 *	according to national and local security considerations, and to access the InterNet according to any security restrictions required by the duly elected
 *	government of the nation in question and the implementation of the security considerations.
 *
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application
 *	source code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or
 *	if you violate International or Canadian Legal Restrictions on Software Development and Deployment.
 *
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian
 *	Application Source Code Development, Deployment, and Distribution.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *
 *	You may obtain a copy of the Open Source Licenses supported at:
 *
    http://gnu.org/
    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen
 *	Sobkow for a commercial license at mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: Apache-2.0-or-later
 *	SPDX-License-Identifier: LGPL-3.0-or-later
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.ycf.fcgenkbobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKb.*;

public class CFGenKbGelCallEditObj
	extends CFGenKbGelInstructionEditObj

	implements ICFGenKbGelCallEditObj
{
	protected ICFGenKbGelSequenceObj optionalParentSeqInst;
	protected ICFGenKbGelInstructionObj optionalLookupCallInst;
	protected ICFGenKbGelCallObj optionalLookupPrevInst;
	protected ICFGenKbGelCallObj optionalLookupNextInst;

	public CFGenKbGelCallEditObj( ICFGenKbGelCallObj argOrig ) {
		super( argOrig );
		optionalParentSeqInst = null;
		optionalLookupCallInst = null;
		optionalLookupPrevInst = null;
		optionalLookupNextInst = null;
	}

	public String getClassCode() {
		return( CFGenKbGelCallObj.CLASS_CODE );
	}

	public String getGenDefName() {
		return( "GelCall" );
	}

	public ICFLibAnyObj getScope() {
		return( super.getScope() );
	}

	public ICFLibAnyObj getObjScope() {
		return( super.getObjScope() );
	}

	public String getObjName() {
		String objName;
		long val = getRequiredGelInstId();
		objName = Long.toString( val );
		return( objName );
	}

	public ICFLibAnyObj getObjQualifier( Class qualifyingClass ) {
		ICFLibAnyObj container = this;
		if( qualifyingClass != null ) {
			while( container != null ) {
				if( container instanceof ICFGenKbClusterObj ) {
					break;
				}
				else if( container instanceof ICFGenKbTenantObj ) {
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
				if( container instanceof ICFGenKbClusterObj ) {
					break;
				}
				else if( container instanceof ICFGenKbTenantObj ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		return( container );
	}

	public ICFLibAnyObj getNamedObject( String objName ) {
		String nextName;
		String remainingName;
		ICFLibAnyObj subObj = null;
		ICFLibAnyObj retObj;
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

	public String getObjQualifiedName() {
		String qualName = getObjName();
		ICFLibAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof ICFGenKbClusterObj ) {
				container = null;
			}
			else if( container instanceof ICFGenKbTenantObj ) {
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

	public ICFGenKbGelInstructionObj realise() {
		// We realise this so that it's buffer will get copied to orig during realization
		ICFGenKbGelCallObj retobj = getSchema().getGelCallTableObj().realiseGelCall( (ICFGenKbGelCallObj)this );
		return( retobj );
	}

	public void forget() {
		getOrigAsGelCall().forget();
	}

	public ICFGenKbGelInstructionObj create() {
		copyBuffToOrig();
		ICFGenKbGelCallObj retobj = ((ICFGenKbSchemaObj)getOrigAsGelCall().getSchema()).getGelCallTableObj().createGelCall( getOrigAsGelCall() );
		if( retobj == getOrigAsGelCall() ) {
			copyOrigToBuff();
		}
		return( retobj );
	}

	public CFGenKbGelInstructionEditObj update() {
		getSchema().getGelCallTableObj().updateGelCall( (ICFGenKbGelCallObj)this );
		return( null );
	}

	public CFGenKbGelInstructionEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFLibUsageException( getClass(), "delete", "Cannot delete a new instance" );
		}
		getSchema().getGelCallTableObj().deleteGelCall( getOrigAsGelCall() );
		return( null );
	}

	public ICFGenKbGelCallTableObj getGelCallTable() {
		return( orig.getSchema().getGelCallTableObj() );
	}

	public ICFGenKbGelCallEditObj getEditAsGelCall() {
		return( (ICFGenKbGelCallEditObj)this );
	}

	public ICFGenKbGelCallObj getOrigAsGelCall() {
		return( (ICFGenKbGelCallObj)orig );
	}

	public CFGenKbGelInstructionBuff getBuff() {
		if( buff == null ) {
			buff = ((ICFGenKbSchema)getOrigAsGelCall().getSchema().getBackingStore()).getFactoryGelCall().newBuff();
			buff.set( orig.getBuff() );
		}
		return( buff );
	}

	public void setBuff( CFGenKbGelInstructionBuff value ) {
		if( buff != value ) {
			super.setBuff( value );
			optionalParentSeqInst = null;
			optionalLookupCallInst = null;
			optionalLookupPrevInst = null;
			optionalLookupNextInst = null;
		}
	}

	public CFGenKbGelCallBuff getGelCallBuff() {
		return( (CFGenKbGelCallBuff)getBuff() );
	}

	public Long getOptionalSeqInstTenantId() {
		return( getGelCallBuff().getOptionalSeqInstTenantId() );
	}

	public Long getOptionalSeqInstGelCacheId() {
		return( getGelCallBuff().getOptionalSeqInstGelCacheId() );
	}

	public Long getOptionalSeqInstId() {
		return( getGelCallBuff().getOptionalSeqInstId() );
	}

	public Long getOptionalCallInstTenantId() {
		return( getGelCallBuff().getOptionalCallInstTenantId() );
	}

	public Long getOptionalCallInstGelCacheId() {
		return( getGelCallBuff().getOptionalCallInstGelCacheId() );
	}

	public Long getOptionalCallInstId() {
		return( getGelCallBuff().getOptionalCallInstId() );
	}

	public Long getOptionalPrevInstTenantId() {
		return( getGelCallBuff().getOptionalPrevInstTenantId() );
	}

	public Long getOptionalPrevInstGelCacheId() {
		return( getGelCallBuff().getOptionalPrevInstGelCacheId() );
	}

	public Long getOptionalPrevInstGelInstId() {
		return( getGelCallBuff().getOptionalPrevInstGelInstId() );
	}

	public Long getOptionalNextInstTenantId() {
		return( getGelCallBuff().getOptionalNextInstTenantId() );
	}

	public Long getOptionalNextInstGelCacheId() {
		return( getGelCallBuff().getOptionalNextInstGelCacheId() );
	}

	public Long getOptionalNextInstGelInstId() {
		return( getGelCallBuff().getOptionalNextInstGelInstId() );
	}

	public ICFGenKbGelSequenceObj getOptionalParentSeqInst() {
		return( getOptionalParentSeqInst( false ) );
	}

	public ICFGenKbGelSequenceObj getOptionalParentSeqInst( boolean forceRead ) {
		if( forceRead || ( optionalParentSeqInst == null ) ) {
			boolean anyMissing = false;
			if( getGelCallBuff().getOptionalSeqInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelCallBuff().getOptionalSeqInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelCallBuff().getOptionalSeqInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				ICFGenKbGelSequenceObj obj = ((ICFGenKbSchemaObj)getOrigAsGelCall().getSchema()).getGelSequenceTableObj().readGelSequenceByPIdx( getGelCallBuff().getOptionalSeqInstTenantId(),
					getGelCallBuff().getOptionalSeqInstGelCacheId(),
					getGelCallBuff().getOptionalSeqInstId() );
				optionalParentSeqInst = obj;
			}
		}
		return( optionalParentSeqInst );
	}

	public void setOptionalParentSeqInst( ICFGenKbGelSequenceObj value ) {
			if( buff == null ) {
				getGelCallBuff();
			}
			if( value != null ) {
				getGelCallBuff().setOptionalSeqInstTenantId( value.getRequiredTenantId() );
				getGelCallBuff().setOptionalSeqInstGelCacheId( value.getRequiredGelCacheId() );
				getGelCallBuff().setOptionalSeqInstId( value.getRequiredGelInstId() );
			}
			else {
				getGelCallBuff().setOptionalSeqInstTenantId( null );
				getGelCallBuff().setOptionalSeqInstGelCacheId( null );
				getGelCallBuff().setOptionalSeqInstId( null );
			}
			optionalParentSeqInst = value;
	}

	public ICFGenKbGelInstructionObj getOptionalLookupCallInst() {
		return( getOptionalLookupCallInst( false ) );
	}

	public ICFGenKbGelInstructionObj getOptionalLookupCallInst( boolean forceRead ) {
		if( forceRead || ( optionalLookupCallInst == null ) ) {
			boolean anyMissing = false;
			if( getGelCallBuff().getOptionalCallInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelCallBuff().getOptionalCallInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelCallBuff().getOptionalCallInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				ICFGenKbGelInstructionObj obj = ((ICFGenKbSchemaObj)getOrigAsGelCall().getSchema()).getGelInstructionTableObj().readGelInstructionByPIdx( getGelCallBuff().getOptionalCallInstTenantId(),
					getGelCallBuff().getOptionalCallInstGelCacheId(),
					getGelCallBuff().getOptionalCallInstId() );
				optionalLookupCallInst = obj;
			}
		}
		return( optionalLookupCallInst );
	}

	public void setOptionalLookupCallInst( ICFGenKbGelInstructionObj value ) {
			if( buff == null ) {
				getGelCallBuff();
			}
			if( value != null ) {
				getGelCallBuff().setOptionalCallInstTenantId( value.getRequiredTenantId() );
				getGelCallBuff().setOptionalCallInstGelCacheId( value.getRequiredGelCacheId() );
				getGelCallBuff().setOptionalCallInstId( value.getRequiredGelInstId() );
			}
			else {
				getGelCallBuff().setOptionalCallInstTenantId( null );
				getGelCallBuff().setOptionalCallInstGelCacheId( null );
				getGelCallBuff().setOptionalCallInstId( null );
			}
			optionalLookupCallInst = value;
	}

	public ICFGenKbGelCallObj getOptionalLookupPrevInst() {
		return( getOptionalLookupPrevInst( false ) );
	}

	public ICFGenKbGelCallObj getOptionalLookupPrevInst( boolean forceRead ) {
		if( forceRead || ( optionalLookupPrevInst == null ) ) {
			boolean anyMissing = false;
			if( getGelCallBuff().getOptionalPrevInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelCallBuff().getOptionalPrevInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelCallBuff().getOptionalPrevInstGelInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				ICFGenKbGelCallObj obj = ((ICFGenKbSchemaObj)getOrigAsGelCall().getSchema()).getGelCallTableObj().readGelCallByPIdx( getGelCallBuff().getOptionalPrevInstTenantId(),
					getGelCallBuff().getOptionalPrevInstGelCacheId(),
					getGelCallBuff().getOptionalPrevInstGelInstId() );
				optionalLookupPrevInst = obj;
			}
		}
		return( optionalLookupPrevInst );
	}

	public void setOptionalLookupPrevInst( ICFGenKbGelCallObj value ) {
			if( buff == null ) {
				getGelCallBuff();
			}
			if( value != null ) {
				getGelCallBuff().setOptionalPrevInstTenantId( value.getRequiredTenantId() );
				getGelCallBuff().setOptionalPrevInstGelCacheId( value.getRequiredGelCacheId() );
				getGelCallBuff().setOptionalPrevInstGelInstId( value.getRequiredGelInstId() );
			}
			else {
				getGelCallBuff().setOptionalPrevInstTenantId( null );
				getGelCallBuff().setOptionalPrevInstGelCacheId( null );
				getGelCallBuff().setOptionalPrevInstGelInstId( null );
			}
			optionalLookupPrevInst = value;
	}

	public ICFGenKbGelCallObj getOptionalLookupNextInst() {
		return( getOptionalLookupNextInst( false ) );
	}

	public ICFGenKbGelCallObj getOptionalLookupNextInst( boolean forceRead ) {
		if( forceRead || ( optionalLookupNextInst == null ) ) {
			boolean anyMissing = false;
			if( getGelCallBuff().getOptionalNextInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelCallBuff().getOptionalNextInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelCallBuff().getOptionalNextInstGelInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				ICFGenKbGelCallObj obj = ((ICFGenKbSchemaObj)getOrigAsGelCall().getSchema()).getGelCallTableObj().readGelCallByPIdx( getGelCallBuff().getOptionalNextInstTenantId(),
					getGelCallBuff().getOptionalNextInstGelCacheId(),
					getGelCallBuff().getOptionalNextInstGelInstId() );
				optionalLookupNextInst = obj;
			}
		}
		return( optionalLookupNextInst );
	}

	public void setOptionalLookupNextInst( ICFGenKbGelCallObj value ) {
			if( buff == null ) {
				getGelCallBuff();
			}
			if( value != null ) {
				getGelCallBuff().setOptionalNextInstTenantId( value.getRequiredTenantId() );
				getGelCallBuff().setOptionalNextInstGelCacheId( value.getRequiredGelCacheId() );
				getGelCallBuff().setOptionalNextInstGelInstId( value.getRequiredGelInstId() );
			}
			else {
				getGelCallBuff().setOptionalNextInstTenantId( null );
				getGelCallBuff().setOptionalNextInstGelCacheId( null );
				getGelCallBuff().setOptionalNextInstGelInstId( null );
			}
			optionalLookupNextInst = value;
	}

	public void copyBuffToOrig() {
		CFGenKbGelCallBuff origBuff = getOrigAsGelCall().getGelCallBuff();
		CFGenKbGelCallBuff myBuff = getGelCallBuff();
		origBuff.set( myBuff );
	}

	public void copyOrigToBuff() {
		CFGenKbGelCallBuff origBuff = getOrigAsGelCall().getGelCallBuff();
		CFGenKbGelCallBuff myBuff = getGelCallBuff();
		myBuff.set( origBuff );
	}
}fcgenkbobj;
