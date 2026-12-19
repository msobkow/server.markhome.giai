/*
 *	server.markhome.giai.v1_1.ycf.v2_13.cfcore - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 2.13 Code Fractal Core
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mailto:mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 2.13 Code Fractal Core source code components are Licensed under the GiAI Ethical General Public License, Version 1.1 or later,
 *	or under a GiAI Ethical Commercial License (see samples for details about what capabilties each Commercial License grants.) This GiAI 1.1 Yorkton Code Fractal 2.13 Business
 *	Application Model project is licensed under the GiAI Ethical General Public License, Version 1.1 or later, or under a GiAI Ethical Commercial License purchased from Mark
 *	Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal requirements for your product and tool development plans, arranging
 *	payment using Canadian legal currency transfer facilities, and receiving your customized Commercial License granting permission to extend and enhance the licensed code.
 *	The specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI Yorkton Code Fractal Code Fractal Core is an "ethical" project because all of the source code requires that users, developers, integrators, or distributors
 *	of any kind rely on from this code base must comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court of Canada, usually
 *	through Canadian Charter of Rights cases. The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court interpretations,
 *	it provides solid guarantees of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make political
 *	and religious choices as you see fit, and to expect to be treated with a modicum of courtesy in public. These rights don't just apply to Canadian Citizens, but to anybody
 *	who is in Canada that is a Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is
 *	that the GiAI Ethical license DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian
 *	Charter of Rights. Human Rights are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada.
 *
 *	Period. No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI Yorkton Code Fractal Code Fractal Core are licensed under Ethical GPL terms, only civilized nations that respect human rights as described by
 *	the Canadian Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the core GiAI technology. If your nation is guilty of war crimes, genocide,
 *	invading other nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the
 *	pursuit of a happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic
 *	Human Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation violates fundamental human rights as described above. An Ethical Development License
 *	grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the business environment of the client,
 *	but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only direct employees of the organization may even use the
 *	resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted the
 *	right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any organizational
 *	or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally granted the
 *	right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally granted the
 *	rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of service provisioning,
 *	divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization, the terms of the license
 *	have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URLs.  You should also have received samples of the various GiAI licenses with this module of application code or configuration
 *	and driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *		https://github.com/msobkow/server.markhome.giai/blob/main/giai-v1_1-ethical-general-public-license.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/giai-v1_1-ethical-library-general-public-license.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/sample-giai-v1_1-ethical-development-license.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/sample-giai-v1_1-ethical-deployment-license.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/sample-giai-v1_1-ethical-distribution-license.txt
 *		https://github.com/msobkow/server.markhome.giai/blob/main/sample-giai-v1_1-transferrable-ethical-license.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mailto:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-giai-v1_1-ethical-general-public-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.ycf.v2_13.cfcore;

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
}
